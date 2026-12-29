package com.hbm.rbmk;

import com.hbm.item.RbmkFuelItem;
import com.hbm.menu.RbmkFuelRodMenu;
import com.hbm.radiation.ChunkRadiationManager;
import com.hbm.registry.ModBlockEntities;
import com.hbm.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class RbmkFuelRodBlockEntity extends RbmkColumnBlockEntity implements MenuProvider {
    public static final int SLOT_FUEL = 0;
    private static final int NEUTRON_RANGE = 4;

    private final ItemStackHandler items = new ItemStackHandler(1) {
        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return stack.getItem() instanceof RbmkFuelItem;
        }

        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private double lastFlux;
    private double pendingFlux;

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> (int) Math.round(heat);
                case 1 -> (int) MELTDOWN_TEMP;
                case 2 -> (int) Math.round(lastFlux * 10.0);
                case 3 -> getFuelPercent();
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            // Read-only telemetry synced from server.
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public RbmkFuelRodBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.RBMK_FUEL_ROD_BE.get(), pos, blockState);
    }

    public ItemStackHandler getItems() {
        return items;
    }

    public ContainerData getData() {
        return data;
    }

    public void addPendingFlux(double flux) {
        this.pendingFlux += Math.max(0.0, flux);
    }

    public int getFuelPercent() {
        ItemStack stack = items.getStackInSlot(SLOT_FUEL);
        if (stack.getItem() instanceof RbmkFuelItem fuel) {
            return fuel.getRemainingPercent(stack);
        }
        return 0;
    }

    public void dropContents() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(items.getSlots());
        for (int i = 0; i < items.getSlots(); i++) {
            container.setItem(i, items.getStackInSlot(i));
        }
        Containers.dropContents(level, worldPosition, container);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, RbmkFuelRodBlockEntity be) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        ItemStack stack = be.items.getStackInSlot(SLOT_FUEL);
        if (stack.getItem() instanceof RbmkFuelItem fuel) {
            double totalFlux = fuel.getSelfRate() + be.pendingFlux;
            be.pendingFlux = 0.0;
            be.lastFlux = totalFlux;

            // Heat generation scaled by reactivity and flux
            be.heat += totalFlux * fuel.getHeatPerFlux() * 0.05;

            // Emit neutron rays in 4 horizontal directions
            double emitted = totalFlux * 0.35 * fuel.getReactivity();
            for (Direction dir : Direction.Plane.HORIZONTAL) {
                be.emitNeutronRay(serverLevel, dir, emitted);
            }

            // Fuel depletion & chunk radiation every second
            if (serverLevel.getGameTime() % 20L == 0L) {
                ChunkRadiationManager.incrementRad(serverLevel, pos, fuel.getRadPerSecond() * 0.5f);
                int nextDamage = stack.getDamageValue() + 1;
                if (nextDamage >= stack.getMaxDamage()) {
                    be.items.setStackInSlot(SLOT_FUEL, new ItemStack(ModItems.NUCLEAR_WASTE.get()));
                } else {
                    stack.setDamageValue(nextDamage);
                    be.items.setStackInSlot(SLOT_FUEL, stack);
                }
            }
            be.setChanged();
        } else {
            be.pendingFlux = 0.0;
            be.lastFlux = 0.0;
        }

        be.diffuseHeat(serverLevel);

        if (be.heat >= MELTDOWN_TEMP) {
            be.triggerMeltdown(serverLevel);
        }
    }

    private void emitNeutronRay(ServerLevel level, Direction dir, double initialFlux) {
        double flux = initialFlux;
        for (int step = 1; step <= NEUTRON_RANGE && flux > 0.05; step++) {
            BlockPos targetPos = worldPosition.relative(dir, step);
            BlockEntity target = level.getBlockEntity(targetPos);
            if (!(target instanceof RbmkColumnBlockEntity)) {
                break;
            }
            if (target instanceof RbmkModeratorBlockEntity) {
                flux *= 1.5;
            } else if (target instanceof RbmkControlRodBlockEntity control) {
                flux *= control.getWithdrawalLevel();
                if (flux <= 0.01) {
                    break;
                }
            } else if (target instanceof RbmkReflectorBlockEntity) {
                this.pendingFlux += flux * 0.85;
                break;
            } else if (target instanceof RbmkFuelRodBlockEntity otherRod) {
                otherRod.addPendingFlux(flux);
                flux *= 0.5;
            }
        }
    }

    @Override
    public String getColumnName() {
        return "RBMK Fuel Channel";
    }

    @Override
    public String getTelemetryLine() {
        return String.format("%s | Temp: %.1f°C | Flux: %.1f | Fuel: %d%%", getColumnName(), heat, lastFlux, getFuelPercent());
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Items", items.serializeNBT(registries));
        tag.putDouble("LastFlux", lastFlux);
        tag.putDouble("PendingFlux", pendingFlux);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Items")) {
            items.deserializeNBT(registries, tag.getCompound("Items"));
        }
        lastFlux = tag.getDouble("LastFlux");
        pendingFlux = tag.getDouble("PendingFlux");
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.hbm.rbmk_fuel_rod");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new RbmkFuelRodMenu(containerId, playerInventory, this, data);
    }
}

package com.hbm.block.entity;

import com.hbm.api.energy.HbmEnergyStorage;
import com.hbm.block.CoalGeneratorBlock;
import com.hbm.menu.CoalGeneratorMenu;
import com.hbm.registry.ModBlockEntities;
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
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class CoalGeneratorBlockEntity extends BlockEntity implements MenuProvider {
    public static final int SLOT_FUEL = 0;
    public static final long CAPACITY = 50_000L;
    public static final long MAX_EXTRACT = 5_000L;
    public static final long HE_PER_TICK = 25L;
    private static final int PUSH_PER_SIDE = 500;

    private final ItemStackHandler items = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private final HbmEnergyStorage energyStorage = new HbmEnergyStorage(CAPACITY, 0L, MAX_EXTRACT, this::setChanged);

    private int burnTime;
    private int burnDuration;

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> burnTime;
                case 1 -> burnDuration;
                case 2 -> (int) Math.min(Integer.MAX_VALUE, energyStorage.getEnergyHE());
                case 3 -> (int) Math.min(Integer.MAX_VALUE, energyStorage.getMaxEnergyHE());
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> burnTime = value;
                case 1 -> burnDuration = value;
                case 2 -> energyStorage.setEnergyHE(value);
                default -> {}
            }
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public CoalGeneratorBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.COAL_GENERATOR_BE.get(), pos, blockState);
    }

    public ItemStackHandler getItems() {
        return items;
    }

    public HbmEnergyStorage getEnergyStorage() {
        return energyStorage;
    }

    public ContainerData getData() {
        return data;
    }

    public void dropContents() {
        if (level == null) {
            return;
        }
        SimpleContainer container = new SimpleContainer(items.getSlots());
        for (int i = 0; i < items.getSlots(); i++) {
            container.setItem(i, items.getStackInSlot(i));
        }
        Containers.dropContents(level, worldPosition, container);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, CoalGeneratorBlockEntity be) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        boolean wasLit = be.burnTime > 0;
        boolean dirty = false;

        if (be.burnTime > 0) {
            be.burnTime--;
            be.energyStorage.setEnergyHE(be.energyStorage.getEnergyHE() + HE_PER_TICK);
            dirty = true;
        }

        if (be.burnTime <= 0 && be.energyStorage.getEnergyHE() < be.energyStorage.getMaxEnergyHE()) {
            ItemStack fuel = be.items.getStackInSlot(SLOT_FUEL);
            int fuelTicks = fuel.getBurnTime(RecipeType.SMELTING);
            if (fuelTicks > 0) {
                be.burnDuration = fuelTicks;
                be.burnTime = fuelTicks;
                if (fuel.hasCraftingRemainingItem()) {
                    be.items.setStackInSlot(SLOT_FUEL, fuel.getCraftingRemainingItem());
                } else {
                    fuel.shrink(1);
                }
                dirty = true;
            }
        }

        // Push HE to adjacent cables / machines / batteries.
        if (be.energyStorage.getEnergyHE() > 0L) {
            for (Direction dir : Direction.values()) {
                if (be.energyStorage.getEnergyHE() <= 0L) {
                    break;
                }
                BlockPos neighborPos = pos.relative(dir);
                IEnergyStorage target = serverLevel.getCapability(Capabilities.EnergyStorage.BLOCK, neighborPos, dir.getOpposite());
                if (target != null && target.canReceive()) {
                    int toSend = (int) Math.min(PUSH_PER_SIDE, be.energyStorage.getEnergyHE());
                    int accepted = target.receiveEnergy(toSend, false);
                    if (accepted > 0) {
                        be.energyStorage.extractHE(accepted, false);
                    }
                }
            }
        }

        boolean isLit = be.burnTime > 0;
        if (wasLit != isLit) {
            serverLevel.setBlock(pos, state.setValue(CoalGeneratorBlock.LIT, isLit), Block.UPDATE_ALL);
            dirty = true;
        }

        if (dirty) {
            be.setChanged();
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Items", items.serializeNBT(registries));
        energyStorage.saveAdditional(tag);
        tag.putInt("BurnTime", burnTime);
        tag.putInt("BurnDuration", burnDuration);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Items")) {
            items.deserializeNBT(registries, tag.getCompound("Items"));
        }
        energyStorage.loadAdditional(tag);
        burnTime = tag.getInt("BurnTime");
        burnDuration = tag.getInt("BurnDuration");
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.hbm.coal_generator");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new CoalGeneratorMenu(containerId, playerInventory, this, data);
    }
}

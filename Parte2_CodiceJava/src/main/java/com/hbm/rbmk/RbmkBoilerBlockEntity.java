package com.hbm.rbmk;

import com.hbm.api.fluid.HbmFluidTank;
import com.hbm.menu.RbmkBoilerMenu;
import com.hbm.registry.ModBlockEntities;
import com.hbm.registry.ModFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import javax.annotation.Nullable;

public class RbmkBoilerBlockEntity extends RbmkColumnBlockEntity implements MenuProvider {
    public static final int WATER_CAPACITY = 16_000;
    public static final int STEAM_CAPACITY = 32_000;
    private static final int PUSH_PER_SIDE = 500;

    private final HbmFluidTank waterTank = new HbmFluidTank(
            WATER_CAPACITY,
            stack -> stack.is(Fluids.WATER),
            this::setChanged
    );

    private final HbmFluidTank steamTank = new HbmFluidTank(
            STEAM_CAPACITY,
            stack -> stack.is(ModFluids.STEAM.get()),
            this::setChanged
    );

    private final IFluidHandler combinedHandler = new IFluidHandler() {
        @Override
        public int getTanks() {
            return 2;
        }

        @Override
        public FluidStack getFluidInTank(int tank) {
            return tank == 0 ? waterTank.getFluid() : steamTank.getFluid();
        }

        @Override
        public int getTankCapacity(int tank) {
            return tank == 0 ? waterTank.getCapacity() : steamTank.getCapacity();
        }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) {
            return tank == 0 ? waterTank.isFluidValid(stack) : steamTank.isFluidValid(stack);
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            return waterTank.fill(resource, action);
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            return steamTank.drain(resource, action);
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            return steamTank.drain(maxDrain, action);
        }
    };

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> (int) Math.round(heat);
                case 1 -> waterTank.getFluidAmount();
                case 2 -> steamTank.getFluidAmount();
                case 3 -> STEAM_CAPACITY;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            // Read-only telemetry.
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public RbmkBoilerBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.RBMK_BOILER_BE.get(), pos, blockState);
    }

    public HbmFluidTank getWaterTank() { return waterTank; }
    public HbmFluidTank getSteamTank() { return steamTank; }
    public IFluidHandler getFluidHandler() { return combinedHandler; }
    public ContainerData getData() { return data; }

    public static void serverTick(Level level, BlockPos pos, BlockState state, RbmkBoilerBlockEntity be) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        // Boil water into steam if heat > 100°C
        if (be.heat > 100.0 && be.waterTank.getFluidAmount() > 0 && be.steamTank.getSpace() >= 10) {
            int maxFromHeat = Math.min(20, (int) ((be.heat - 100.0) / 15.0) + 1);
            int maxFromSpace = be.steamTank.getSpace() / 10;
            int waterUsed = Math.min(be.waterTank.getFluidAmount(), Math.min(maxFromHeat, maxFromSpace));
            if (waterUsed > 0) {
                be.waterTank.drain(waterUsed, IFluidHandler.FluidAction.EXECUTE);
                be.steamTank.fill(new FluidStack(ModFluids.STEAM.get(), waterUsed * 10), IFluidHandler.FluidAction.EXECUTE);
                be.heat = Math.max(AMBIENT_TEMP, be.heat - waterUsed * 1.8);
                be.setChanged();
            }
        }

        // Push steam to adjacent fluid handlers / ducts
        if (!be.steamTank.isEmpty()) {
            for (Direction dir : Direction.values()) {
                if (be.steamTank.isEmpty()) break;
                BlockPos neighborPos = pos.relative(dir);
                IFluidHandler target = serverLevel.getCapability(Capabilities.FluidHandler.BLOCK, neighborPos, dir.getOpposite());
                if (target != null) {
                    FluidStack sim = be.steamTank.drain(PUSH_PER_SIDE, IFluidHandler.FluidAction.SIMULATE);
                    if (!sim.isEmpty()) {
                        int filled = target.fill(sim, IFluidHandler.FluidAction.EXECUTE);
                        if (filled > 0) {
                            be.steamTank.drain(filled, IFluidHandler.FluidAction.EXECUTE);
                        }
                    }
                }
            }
        }

        be.diffuseHeat(serverLevel);
    }

    @Override
    public String getColumnName() {
        return "RBMK Steam Channel";
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        waterTank.saveAdditional(tag, registries, "WaterTank");
        steamTank.saveAdditional(tag, registries, "SteamTank");
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        waterTank.loadAdditional(tag, registries, "WaterTank");
        steamTank.loadAdditional(tag, registries, "SteamTank");
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.hbm.rbmk_boiler");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new RbmkBoilerMenu(containerId, playerInventory, this, data);
    }
}

package com.hbm.block.entity;

import com.hbm.api.energy.HbmEnergyStorage;
import com.hbm.api.fluid.HbmFluidTank;
import com.hbm.menu.SteamTurbineMenu;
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
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import javax.annotation.Nullable;

public class SteamTurbineBlockEntity extends BlockEntity implements MenuProvider {
    public static final int STEAM_CAPACITY = 32_000;
    public static final long ENERGY_CAPACITY = 1_000_000L;
    public static final long MAX_EXTRACT = 10_000L;
    private static final int MAX_STEAM_PER_TICK = 200;
    private static final long HE_PER_MB_STEAM = 25L; // 200 mB/t -> 5,000 HE/t
    private static final int PUSH_PER_SIDE = 5_000;

    private final HbmFluidTank steamTank = new HbmFluidTank(
            STEAM_CAPACITY,
            stack -> stack.is(ModFluids.STEAM.get()),
            this::setChanged
    );

    private final HbmEnergyStorage energyStorage = new HbmEnergyStorage(ENERGY_CAPACITY, 0L, MAX_EXTRACT, this::setChanged);

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> steamTank.getFluidAmount();
                case 1 -> STEAM_CAPACITY;
                case 2 -> (int) Math.min(Integer.MAX_VALUE, energyStorage.getEnergyHE());
                case 3 -> (int) Math.min(Integer.MAX_VALUE, energyStorage.getMaxEnergyHE());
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

    public SteamTurbineBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.STEAM_TURBINE_BE.get(), pos, blockState);
    }

    public HbmFluidTank getSteamTank() { return steamTank; }
    public HbmEnergyStorage getEnergyStorage() { return energyStorage; }
    public ContainerData getData() { return data; }

    public static void serverTick(Level level, BlockPos pos, BlockState state, SteamTurbineBlockEntity be) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        // Convert steam into HE
        long freeSpace = be.energyStorage.getMaxEnergyHE() - be.energyStorage.getEnergyHE();
        if (!be.steamTank.isEmpty() && freeSpace >= HE_PER_MB_STEAM) {
            int maxByEnergy = (int) Math.min(MAX_STEAM_PER_TICK, freeSpace / HE_PER_MB_STEAM);
            int steamToUse = Math.min(be.steamTank.getFluidAmount(), maxByEnergy);
            if (steamToUse > 0) {
                be.steamTank.drain(steamToUse, IFluidHandler.FluidAction.EXECUTE);
                be.energyStorage.setEnergyHE(be.energyStorage.getEnergyHE() + steamToUse * HE_PER_MB_STEAM);
            }
        }

        // Push HE to adjacent cables / batteries / machines
        if (be.energyStorage.getEnergyHE() > 0L) {
            for (Direction dir : Direction.values()) {
                if (be.energyStorage.getEnergyHE() <= 0L) break;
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
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        steamTank.saveAdditional(tag, registries, "SteamTank");
        energyStorage.saveAdditional(tag);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        steamTank.loadAdditional(tag, registries, "SteamTank");
        energyStorage.loadAdditional(tag);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.hbm.steam_turbine");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new SteamTurbineMenu(containerId, playerInventory, this, data);
    }
}

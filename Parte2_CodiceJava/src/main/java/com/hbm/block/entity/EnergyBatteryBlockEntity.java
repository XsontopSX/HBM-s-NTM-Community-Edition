package com.hbm.block.entity;

import com.hbm.api.energy.HbmEnergyStorage;
import com.hbm.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class EnergyBatteryBlockEntity extends BlockEntity {
    public static final long CAPACITY = 1_000_000L;
    public static final long MAX_TRANSFER = 10_000L;

    private final HbmEnergyStorage energyStorage = new HbmEnergyStorage(
            CAPACITY,
            MAX_TRANSFER,
            MAX_TRANSFER,
            this::setChanged
    );

    public EnergyBatteryBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.ENERGY_BATTERY_BE.get(), pos, blockState);
    }

    public HbmEnergyStorage getEnergyStorage() {
        return energyStorage;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        energyStorage.saveAdditional(tag);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        energyStorage.loadAdditional(tag);
    }
}

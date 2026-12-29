package com.hbm.block.entity;

import com.hbm.api.energy.HbmEnergyStorage;
import com.hbm.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

public class RedCableBlockEntity extends BlockEntity {
    public static final long CAPACITY = 20_000L;
    public static final long MAX_TRANSFER = 10_000L;
    private static final int PUSH_PER_SIDE = 2_000;

    private final HbmEnergyStorage energyStorage = new HbmEnergyStorage(
            CAPACITY,
            MAX_TRANSFER,
            MAX_TRANSFER,
            this::setChanged
    );

    public RedCableBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.RED_CABLE_BE.get(), pos, blockState);
    }

    public HbmEnergyStorage getEnergyStorage() {
        return energyStorage;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, RedCableBlockEntity cable) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        long stored = cable.energyStorage.getEnergyHE();
        if (stored <= 0L) {
            return;
        }

        // First push to non-cable energy receivers, then equalize with neighboring cables.
        for (Direction dir : Direction.values()) {
            if (cable.energyStorage.getEnergyHE() <= 0L) {
                break;
            }
            BlockPos neighborPos = pos.relative(dir);
            BlockEntity neighborBe = serverLevel.getBlockEntity(neighborPos);
            if (neighborBe instanceof RedCableBlockEntity) {
                continue;
            }
            IEnergyStorage target = serverLevel.getCapability(Capabilities.EnergyStorage.BLOCK, neighborPos, dir.getOpposite());
            if (target != null && target.canReceive()) {
                int toSend = (int) Math.min(PUSH_PER_SIDE, cable.energyStorage.getEnergyHE());
                int accepted = target.receiveEnergy(toSend, false);
                if (accepted > 0) {
                    cable.energyStorage.extractHE(accepted, false);
                }
            }
        }

        for (Direction dir : Direction.values()) {
            long current = cable.energyStorage.getEnergyHE();
            if (current <= 1L) {
                break;
            }
            BlockPos neighborPos = pos.relative(dir);
            if (serverLevel.getBlockEntity(neighborPos) instanceof RedCableBlockEntity neighborCable) {
                long neighborEnergy = neighborCable.energyStorage.getEnergyHE();
                if (current > neighborEnergy) {
                    long delta = Math.min((current - neighborEnergy) / 2L, PUSH_PER_SIDE);
                    if (delta > 0L) {
                        long accepted = neighborCable.energyStorage.receiveHE(delta, false);
                        if (accepted > 0L) {
                            cable.energyStorage.extractHE(accepted, false);
                        }
                    }
                }
            }
        }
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

package com.hbm.api.energy;

import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.energy.IEnergyStorage;

/**
 * 64-bit HBM Energy (HE) storage with a safe bridge to NeoForge's 32-bit IEnergyStorage (FE).
 */
public class HbmEnergyStorage {
    private static final String TAG_ENERGY = "EnergyHE";

    private long energy;
    private final long capacity;
    private final long maxReceive;
    private final long maxExtract;
    private final Runnable onChanged;
    private final double fePerHe;

    private final IEnergyStorage forgeAdapter = new ForgeEnergyAdapter();

    public HbmEnergyStorage(long capacity, long maxReceive, long maxExtract, Runnable onChanged) {
        this(capacity, maxReceive, maxExtract, 1.0, onChanged);
    }

    public HbmEnergyStorage(long capacity, long maxReceive, long maxExtract, double fePerHe, Runnable onChanged) {
        this.capacity = Math.max(0L, capacity);
        this.maxReceive = Math.max(0L, maxReceive);
        this.maxExtract = Math.max(0L, maxExtract);
        this.fePerHe = fePerHe > 0.0 ? fePerHe : 1.0;
        this.onChanged = onChanged != null ? onChanged : () -> {};
    }

    public long receiveHE(long maxAmount, boolean simulate) {
        if (maxReceive <= 0L || maxAmount <= 0L) {
            return 0L;
        }
        long space = Math.max(0L, capacity - energy);
        long received = Math.min(space, Math.min(maxReceive, maxAmount));
        if (!simulate && received > 0L) {
            energy += received;
            onChanged.run();
        }
        return received;
    }

    public long extractHE(long maxAmount, boolean simulate) {
        if (maxExtract <= 0L || maxAmount <= 0L) {
            return 0L;
        }
        long extracted = Math.min(energy, Math.min(maxExtract, maxAmount));
        if (!simulate && extracted > 0L) {
            energy -= extracted;
            onChanged.run();
        }
        return extracted;
    }

    public long getEnergyHE() {
        return energy;
    }

    public long getMaxEnergyHE() {
        return capacity;
    }

    public void setEnergyHE(long energy) {
        long clamped = Math.max(0L, Math.min(capacity, energy));
        if (this.energy != clamped) {
            this.energy = clamped;
            onChanged.run();
        }
    }

    public boolean canExtract() {
        return maxExtract > 0L;
    }

    public boolean canReceive() {
        return maxReceive > 0L;
    }

    public void saveAdditional(CompoundTag tag) {
        tag.putLong(TAG_ENERGY, energy);
    }

    public void loadAdditional(CompoundTag tag) {
        if (tag.contains(TAG_ENERGY)) {
            this.energy = Math.max(0L, Math.min(capacity, tag.getLong(TAG_ENERGY)));
        }
    }

    public IEnergyStorage asForgeEnergy() {
        return forgeAdapter;
    }

    private static int clampToInt(long value) {
        if (value <= 0L) {
            return 0;
        }
        return value > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) value;
    }

    private final class ForgeEnergyAdapter implements IEnergyStorage {
        @Override
        public int receiveEnergy(int toReceive, boolean simulate) {
            if (!canReceive() || toReceive <= 0) {
                return 0;
            }
            long heRequested = Math.max(1L, Math.round(toReceive / fePerHe));
            long heReceived = receiveHE(heRequested, simulate);
            return clampToInt(Math.round(heReceived * fePerHe));
        }

        @Override
        public int extractEnergy(int toExtract, boolean simulate) {
            if (!canExtract() || toExtract <= 0) {
                return 0;
            }
            long heRequested = Math.max(1L, Math.round(toExtract / fePerHe));
            long heExtracted = extractHE(heRequested, simulate);
            return clampToInt(Math.round(heExtracted * fePerHe));
        }

        @Override
        public int getEnergyStored() {
            return clampToInt(Math.round(getEnergyHE() * fePerHe));
        }

        @Override
        public int getMaxEnergyStored() {
            return clampToInt(Math.round(getMaxEnergyHE() * fePerHe));
        }

        @Override
        public boolean canExtract() {
            return HbmEnergyStorage.this.canExtract();
        }

        @Override
        public boolean canReceive() {
            return HbmEnergyStorage.this.canReceive();
        }
    }
}

package com.hbm.api.fluid;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.Predicate;

/**
 * NeoForge FluidTank extended with HBM change callbacks, traits metadata, and NBT helpers.
 */
public class HbmFluidTank extends FluidTank {
    private final Runnable onChanged;
    private final EnumSet<HbmFluidTrait> traits = EnumSet.noneOf(HbmFluidTrait.class);

    public HbmFluidTank(int capacity, Runnable onChanged) {
        super(capacity);
        this.onChanged = onChanged != null ? onChanged : () -> {};
    }

    public HbmFluidTank(int capacity, Predicate<FluidStack> validator, Runnable onChanged) {
        super(capacity, validator);
        this.onChanged = onChanged != null ? onChanged : () -> {};
    }

    public HbmFluidTank withTraits(HbmFluidTrait... traits) {
        Collections.addAll(this.traits, traits);
        return this;
    }

    public boolean hasTrait(HbmFluidTrait trait) {
        return traits.contains(trait);
    }

    public Set<HbmFluidTrait> getTraits() {
        return Collections.unmodifiableSet(traits);
    }

    @Override
    protected void onContentsChanged() {
        onChanged.run();
    }

    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries, String key) {
        CompoundTag tankTag = new CompoundTag();
        writeToNBT(registries, tankTag);
        tag.put(key, tankTag);
    }

    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries, String key) {
        if (tag.contains(key)) {
            readFromNBT(registries, tag.getCompound(key));
        }
    }
}

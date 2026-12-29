package com.hbm.multiblock;

import com.hbm.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class DummyBlockEntity extends BlockEntity {
    private static final String TAG_CORE_POS = "CorePos";

    @Nullable
    private BlockPos corePos;

    public DummyBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.DUMMY_BE.get(), pos, blockState);
    }

    @Nullable
    public BlockPos getCorePos() {
        return corePos;
    }

    public void setCorePos(BlockPos corePos) {
        this.corePos = corePos;
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (corePos != null) {
            tag.put(TAG_CORE_POS, NbtUtils.writeBlockPos(corePos));
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.corePos = NbtUtils.readBlockPos(tag, TAG_CORE_POS).orElse(null);
    }
}

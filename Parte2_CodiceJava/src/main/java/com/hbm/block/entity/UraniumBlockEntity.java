package com.hbm.block.entity;

import com.hbm.radiation.ChunkRadiationManager;
import com.hbm.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class UraniumBlockEntity extends BlockEntity {
    public static final float RAD_PER_SECOND = 0.5f;

    public UraniumBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.URANIUM_BLOCK_BE.get(), pos, blockState);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, UraniumBlockEntity be) {
        if (level instanceof ServerLevel serverLevel && serverLevel.getGameTime() % 20L == 0L) {
            ChunkRadiationManager.incrementRad(serverLevel, pos, RAD_PER_SECOND);
        }
    }
}

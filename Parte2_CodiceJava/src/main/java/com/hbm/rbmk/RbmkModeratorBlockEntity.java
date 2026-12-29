package com.hbm.rbmk;

import com.hbm.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class RbmkModeratorBlockEntity extends RbmkColumnBlockEntity {
    public RbmkModeratorBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.RBMK_MODERATOR_BE.get(), pos, blockState);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, RbmkModeratorBlockEntity be) {
        if (level instanceof ServerLevel serverLevel) {
            be.diffuseHeat(serverLevel);
        }
    }

    @Override
    public String getColumnName() {
        return "RBMK Graphite Moderator";
    }
}

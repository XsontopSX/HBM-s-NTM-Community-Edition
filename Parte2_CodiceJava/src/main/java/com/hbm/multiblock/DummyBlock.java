package com.hbm.multiblock;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import javax.annotation.Nullable;

/**
 * Invisible structural part of a BlockDummyable multiblock that delegates interactions
 * and destruction back to its core BlockPos.
 */
public class DummyBlock extends BaseEntityBlock {
    public static final MapCodec<DummyBlock> CODEC = simpleCodec(DummyBlock::new);

    public DummyBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DummyBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof DummyBlockEntity dummy && dummy.getCorePos() != null) {
            BlockPos corePos = dummy.getCorePos();
            BlockState coreState = level.getBlockState(corePos);
            if (coreState.getBlock() instanceof BlockDummyable) {
                BlockHitResult coreHit = hitResult.withPosition(corePos);
                return coreState.useWithoutItem(level, player, coreHit);
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!state.is(newState.getBlock()) && !level.isClientSide) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof DummyBlockEntity dummy && dummy.getCorePos() != null) {
                BlockPos corePos = dummy.getCorePos();
                if (level.getBlockState(corePos).getBlock() instanceof BlockDummyable) {
                    level.destroyBlock(corePos, true);
                }
            }
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }
}

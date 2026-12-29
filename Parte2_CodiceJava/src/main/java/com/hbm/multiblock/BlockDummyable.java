package com.hbm.multiblock;

import com.hbm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/**
 * Modern port of HBM 1.7.10's BlockDummyable multiblock pattern.
 *
 * Dimensions convention: {up, down, north, south, east, west} relative to FACING
 * where "north" is forward (towards FACING), "south" is backward, "east" is right, "west" is left.
 */
public abstract class BlockDummyable extends BaseEntityBlock {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    protected BlockDummyable(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    /**
     * Returns relative bounding extents {up, down, forward(north), backward(south), right(east), left(west)}.
     */
    public abstract int[] getDimensions();

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction facing = context.getHorizontalDirection().getOpposite();
        BlockPos origin = context.getClickedPos();
        Level level = context.getLevel();
        if (!canPlaceMultiblock(level, origin, facing, context)) {
            return null;
        }
        return this.defaultBlockState().setValue(FACING, facing);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (level.isClientSide) {
            return;
        }
        Direction facing = state.getValue(FACING);
        for (BlockPos dummyPos : getOccupiedPositions(pos, facing)) {
            level.setBlock(dummyPos, ModBlocks.DUMMY_BLOCK.get().defaultBlockState(), Block.UPDATE_ALL);
            BlockEntity be = level.getBlockEntity(dummyPos);
            if (be instanceof DummyBlockEntity dummy) {
                dummy.setCorePos(pos);
            }
        }
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!state.is(newState.getBlock()) && !level.isClientSide) {
            Direction facing = state.getValue(FACING);
            for (BlockPos dummyPos : getOccupiedPositions(pos, facing)) {
                BlockEntity be = level.getBlockEntity(dummyPos);
                if (be instanceof DummyBlockEntity dummy && pos.equals(dummy.getCorePos())) {
                    // Clear corePos first to avoid recursive destroyBlock back to core.
                    dummy.setCorePos(null);
                    level.removeBlock(dummyPos, false);
                }
            }
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    public List<BlockPos> getOccupiedPositions(BlockPos corePos, Direction facing) {
        int[] dim = getDimensions();
        int up = dim[0];
        int down = dim[1];
        int forward = dim[2];
        int backward = dim[3];
        int right = dim[4];
        int left = dim[5];

        Direction dirForward = facing;
        Direction dirRight = facing.getClockWise();

        List<BlockPos> positions = new ArrayList<>();
        for (int dy = -down; dy <= up; dy++) {
            for (int df = -backward; df <= forward; df++) {
                for (int dr = -left; dr <= right; dr++) {
                    if (dy == 0 && df == 0 && dr == 0) {
                        continue;
                    }
                    BlockPos p = corePos
                            .above(dy)
                            .relative(dirForward, df)
                            .relative(dirRight, dr);
                    positions.add(p);
                }
            }
        }
        return positions;
    }

    private boolean canPlaceMultiblock(Level level, BlockPos corePos, Direction facing, BlockPlaceContext context) {
        for (BlockPos p : getOccupiedPositions(corePos, facing)) {
            if (!level.isInWorldBounds(p)) {
                return false;
            }
            if (!level.getBlockState(p).canBeReplaced(context)) {
                return false;
            }
        }
        return true;
    }
}

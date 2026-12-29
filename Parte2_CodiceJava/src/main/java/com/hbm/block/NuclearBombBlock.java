package com.hbm.block;

import com.hbm.explosion.NuclearExplosionManager;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class NuclearBombBlock extends Block {
    private final int radius;
    private final float radiation;
    private final boolean incendiary;
    private final boolean fallout;

    public NuclearBombBlock(int radius, float radiation, boolean incendiary, boolean fallout, Properties properties) {
        super(properties);
        this.radius = radius;
        this.radiation = radiation;
        this.incendiary = incendiary;
        this.fallout = fallout;
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        if (!level.isClientSide && level instanceof ServerLevel serverLevel && serverLevel.hasNeighborSignal(pos)) {
            detonate(serverLevel, pos);
        }
    }

    public void detonate(ServerLevel level, BlockPos pos) {
        if (level.getBlockState(pos).is(this)) {
            level.removeBlock(pos, false);
            NuclearExplosionManager.trigger(level, pos, radius, radiation, incendiary, fallout);
        }
    }
}

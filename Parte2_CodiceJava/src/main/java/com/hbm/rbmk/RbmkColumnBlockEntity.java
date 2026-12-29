package com.hbm.rbmk;

import com.hbm.radiation.ChunkRadiationManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public abstract class RbmkColumnBlockEntity extends BlockEntity {
    public static final double AMBIENT_TEMP = 20.0;
    public static final double MELTDOWN_TEMP = 1500.0;
    private static final double DIFFUSION_RATE = 0.15;
    private static final double PASSIVE_COOLING = 0.002;

    protected double heat = AMBIENT_TEMP;

    protected RbmkColumnBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    public double getHeat() {
        return heat;
    }

    public void addHeat(double delta) {
        this.heat = Math.max(AMBIENT_TEMP, this.heat + delta);
        setChanged();
    }

    protected void diffuseHeat(ServerLevel level) {
        boolean changed = false;
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            BlockPos nPos = worldPosition.relative(dir);
            if (level.getBlockEntity(nPos) instanceof RbmkColumnBlockEntity neighbor) {
                if (this.heat > neighbor.heat) {
                    double flow = (this.heat - neighbor.heat) * DIFFUSION_RATE;
                    if (flow > 0.01) {
                        this.heat -= flow;
                        neighbor.heat += flow;
                        neighbor.setChanged();
                        changed = true;
                    }
                }
            }
        }
        if (this.heat > AMBIENT_TEMP) {
            double cool = (this.heat - AMBIENT_TEMP) * PASSIVE_COOLING;
            this.heat = Math.max(AMBIENT_TEMP, this.heat - cool);
            changed = true;
        }
        if (changed) {
            setChanged();
        }
    }

    public void onNeutronFlux(ServerLevel level, Direction fromDir, double flux) {
        // Default: absorb silently.
    }

    protected void triggerMeltdown(ServerLevel level) {
        ChunkRadiationManager.incrementRad(level, worldPosition, 500.0f);
        level.removeBlock(worldPosition, false);
        level.explode(
                null,
                worldPosition.getX() + 0.5,
                worldPosition.getY() + 0.5,
                worldPosition.getZ() + 0.5,
                6.0f,
                Level.ExplosionInteraction.TNT
        );
    }

    public String getTelemetryLine() {
        return String.format("%s | Temp: %.1f°C / %.0f°C", getColumnName(), heat, MELTDOWN_TEMP);
    }

    public abstract String getColumnName();

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putDouble("Heat", heat);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Heat")) {
            heat = Math.max(AMBIENT_TEMP, tag.getDouble("Heat"));
        }
    }
}

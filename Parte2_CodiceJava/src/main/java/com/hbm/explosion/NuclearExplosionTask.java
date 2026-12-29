package com.hbm.explosion;

import com.hbm.radiation.ChunkRadiationManager;
import com.hbm.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import java.util.List;

/**
 * Multi-tick MK5 nuclear explosion task. Carves an ellipsoidal crater at a bounded
 * per-tick budget so large detonations never freeze the server tick loop.
 */
public class NuclearExplosionTask {
    private static final int BLOCKS_PER_TICK = 2500;
    private static final int MUSHROOM_TICKS = 120;

    private final ServerLevel level;
    private final BlockPos center;
    private final int radius;
    private final int yRadius;
    private final float radiationAmount;
    private final boolean incendiary;
    private final boolean fallout;

    private int curDx;
    private int curDy;
    private int curDz;
    private boolean carvingDone;
    private boolean falloutDone;
    private boolean shocked;
    private int ageTicks;

    public NuclearExplosionTask(ServerLevel level, BlockPos center, int radius,
                                float radiationAmount, boolean incendiary, boolean fallout) {
        this.level = level;
        this.center = center;
        this.radius = Math.max(4, radius);
        this.yRadius = Math.max(3, (int) Math.round(this.radius * 0.65));
        this.radiationAmount = radiationAmount;
        this.incendiary = incendiary;
        this.fallout = fallout;

        this.curDx = -this.radius;
        this.curDy = this.yRadius;
        this.curDz = -this.radius;
    }

    public ServerLevel getLevel() {
        return level;
    }

    /**
     * @return true when this explosion task is completely finished.
     */
    public boolean tick() {
        if (!shocked) {
            applyInitialShockwave();
            shocked = true;
        }

        if (ageTicks < MUSHROOM_TICKS) {
            spawnMushroomCloud();
        }
        ageTicks++;

        if (!carvingDone) {
            carveCraterSlice();
        } else if (!falloutDone) {
            if (fallout) {
                applySurfaceFallout();
            }
            falloutDone = true;
        }

        return carvingDone && falloutDone && ageTicks >= MUSHROOM_TICKS;
    }

    private void applyInitialShockwave() {
        level.playSound(null, center, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 12.0f, 0.35f);
        level.playSound(null, center, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 12.0f, 0.5f);

        if (radiationAmount > 0.0f) {
            ChunkRadiationManager.incrementRad(level, center, radiationAmount);
            int chunkSpread = Math.max(1, radius / 16);
            for (int cx = -chunkSpread; cx <= chunkSpread; cx++) {
                for (int cz = -chunkSpread; cz <= chunkSpread; cz++) {
                    if (cx == 0 && cz == 0) continue;
                    double d = Math.hypot(cx, cz);
                    if (d <= chunkSpread) {
                        BlockPos target = center.offset(cx * 16, 0, cz * 16);
                        ChunkRadiationManager.incrementRad(level, target, (float) (radiationAmount * 0.35 / d));
                    }
                }
            }
        }

        double shockRange = radius * 1.6;
        AABB box = new AABB(center).inflate(shockRange);
        List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, box);
        for (LivingEntity entity : entities) {
            double dist = Math.sqrt(entity.distanceToSqr(center.getX() + 0.5, center.getY() + 0.5, center.getZ() + 0.5));
            if (dist <= shockRange) {
                float factor = (float) (1.0 - dist / shockRange);
                float dmg = Math.max(4.0f, factor * radius * 2.5f);
                entity.hurt(level.damageSources().explosion(null, null), dmg);
                if (incendiary || factor > 0.35f) {
                    entity.igniteForSeconds(Math.max(4, (int) (factor * 20)));
                }
                double dx = entity.getX() - (center.getX() + 0.5);
                double dz = entity.getZ() - (center.getZ() + 0.5);
                double horiz = Math.max(0.1, Math.hypot(dx, dz));
                entity.push((dx / horiz) * factor * 2.5, factor * 1.4, (dz / horiz) * factor * 2.5);
            }
        }
    }

    private void carveCraterSlice() {
        BlockPos.MutableBlockPos mpos = new BlockPos.MutableBlockPos();
        int processed = 0;
        double r2 = (double) radius * radius;
        double yr2 = (double) yRadius * yRadius;

        while (processed < BLOCKS_PER_TICK) {
            double norm = (curDx * curDx + curDz * curDz) / r2 + (curDy * curDy) / yr2;
            if (norm <= 1.0) {
                int y = center.getY() + curDy;
                if (y > level.getMinBuildHeight() && y < level.getMaxBuildHeight()) {
                    mpos.set(center.getX() + curDx, y, center.getZ() + curDz);
                    BlockState state = level.getBlockState(mpos);
                    if (!state.isAir()) {
                        Block block = state.getBlock();
                        if (block.getExplosionResistance() < 1000.0f) {
                            if (fallout && norm >= 0.85 && curDy < 0 && level.random.nextFloat() < 0.35f) {
                                level.setBlock(mpos, ModBlocks.WASTE_TRINITITE.get().defaultBlockState(), Block.UPDATE_CLIENTS);
                            } else if (incendiary && norm >= 0.90 && level.random.nextFloat() < 0.12f) {
                                level.setBlock(mpos, Blocks.FIRE.defaultBlockState(), Block.UPDATE_CLIENTS);
                            } else {
                                level.setBlock(mpos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
                            }
                        }
                    }
                }
            }
            processed++;

            curDz++;
            if (curDz > radius) {
                curDz = -radius;
                curDx++;
                if (curDx > radius) {
                    curDx = -radius;
                    curDy--;
                    if (curDy < -yRadius) {
                        carvingDone = true;
                        break;
                    }
                }
            }
        }
    }

    private void applySurfaceFallout() {
        int outer = (int) Math.round(radius * 1.35);
        int inner = (int) Math.round(radius * 0.85);
        BlockPos.MutableBlockPos mpos = new BlockPos.MutableBlockPos();

        for (int dx = -outer; dx <= outer; dx += 2) {
            for (int dz = -outer; dz <= outer; dz += 2) {
                double dist = Math.hypot(dx, dz);
                if (dist < inner || dist > outer) continue;
                int x = center.getX() + dx;
                int z = center.getZ() + dz;
                int minY = Math.max(level.getMinBuildHeight() + 1, center.getY() - 10);
                int maxY = Math.min(level.getMaxBuildHeight() - 1, center.getY() + 16);
                for (int y = maxY; y >= minY; y--) {
                    mpos.set(x, y, z);
                    BlockState s = level.getBlockState(mpos);
                    if (s.isAir()) continue;
                    if (s.is(Blocks.GRASS_BLOCK)) {
                        level.setBlock(mpos, ModBlocks.WASTE_GRASS.get().defaultBlockState(), Block.UPDATE_CLIENTS);
                        if (incendiary && level.random.nextFloat() < 0.08f && level.isEmptyBlock(mpos.above())) {
                            level.setBlock(mpos.above(), Blocks.FIRE.defaultBlockState(), Block.UPDATE_CLIENTS);
                        }
                    }
                    break;
                }
            }
        }
    }

    private void spawnMushroomCloud() {
        double cx = center.getX() + 0.5;
        double cy = center.getY() + 2.0;
        double cz = center.getZ() + 0.5;
        double progress = (double) ageTicks / MUSHROOM_TICKS;
        double stemHeight = radius * 1.6 * Math.min(1.0, progress * 1.8);
        double capRadius = radius * 0.75 * Math.min(1.0, Math.max(0.2, (progress - 0.15) * 1.6));

        // Stem
        for (int i = 0; i < 6; i++) {
            double h = level.random.nextDouble() * stemHeight;
            double ang = level.random.nextDouble() * Math.PI * 2.0;
            double r = level.random.nextDouble() * Math.max(1.5, radius * 0.18);
            level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    cx + Math.cos(ang) * r, cy + h, cz + Math.sin(ang) * r,
                    1, 0.2, 0.3, 0.2, 0.04);
            if (ageTicks < 50) {
                level.sendParticles(ParticleTypes.FLAME,
                        cx + Math.cos(ang) * r * 0.7, cy + h * 0.8, cz + Math.sin(ang) * r * 0.7,
                        1, 0.15, 0.2, 0.15, 0.03);
            }
        }

        // Cap
        if (ageTicks > 10) {
            for (int i = 0; i < 12; i++) {
                double ang = level.random.nextDouble() * Math.PI * 2.0;
                double r = level.random.nextDouble() * capRadius;
                double dy = (level.random.nextDouble() - 0.5) * radius * 0.35;
                level.sendParticles(ParticleTypes.LARGE_SMOKE,
                        cx + Math.cos(ang) * r, cy + stemHeight + dy, cz + Math.sin(ang) * r,
                        1, 0.3, 0.2, 0.3, 0.02);
            }
        }

        if (ageTicks == 1) {
            level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, cx, cy, cz, 8, radius * 0.2, 2.0, radius * 0.2, 0.0);
        }
    }
}

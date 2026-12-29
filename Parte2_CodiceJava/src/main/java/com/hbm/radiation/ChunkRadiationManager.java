package com.hbm.radiation;

import com.hbm.registry.ModAttachments;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Per-chunk radiation tracker backed by NeoForge Data Attachments.
 * Tracks only irradiated chunks per dimension for O(active) simulation ticks.
 */
public final class ChunkRadiationManager {
    private static final float MIN_RAD = 0.05f;
    private static final float DECAY_FACTOR = 0.99f;
    private static final float DIFFUSION_FRACTION = 0.05f;
    private static final int[] NEIGHBOR_DX = {1, -1, 0, 0};
    private static final int[] NEIGHBOR_DZ = {0, 0, 1, -1};

    private static final Map<ResourceKey<Level>, Set<ChunkPos>> ACTIVE_CHUNKS = new ConcurrentHashMap<>();

    private ChunkRadiationManager() {
    }

    private static Set<ChunkPos> activeSet(Level level) {
        return ACTIVE_CHUNKS.computeIfAbsent(level.dimension(), k -> ConcurrentHashMap.newKeySet());
    }

    public static float getRadiation(Level level, BlockPos pos) {
        ChunkPos chunkPos = new ChunkPos(pos);
        if (!level.hasChunk(chunkPos.x, chunkPos.z)) {
            return 0.0f;
        }
        LevelChunk chunk = level.getChunk(chunkPos.x, chunkPos.z);
        return chunk.getData(ModAttachments.CHUNK_RADIATION);
    }

    public static void setRadiation(Level level, BlockPos pos, float rad) {
        ChunkPos chunkPos = new ChunkPos(pos);
        if (!level.hasChunk(chunkPos.x, chunkPos.z)) {
            return;
        }
        LevelChunk chunk = level.getChunk(chunkPos.x, chunkPos.z);
        setRadiation(level, chunk, chunkPos, rad);
    }

    private static void setRadiation(Level level, LevelChunk chunk, ChunkPos chunkPos, float rad) {
        float clamped = Math.max(0.0f, rad);
        if (clamped < MIN_RAD) {
            clamped = 0.0f;
            activeSet(level).remove(chunkPos);
        } else {
            activeSet(level).add(chunkPos);
        }
        chunk.setData(ModAttachments.CHUNK_RADIATION, clamped);
    }

    public static void incrementRad(Level level, BlockPos pos, float amount) {
        if (amount == 0.0f) {
            return;
        }
        ChunkPos chunkPos = new ChunkPos(pos);
        if (!level.hasChunk(chunkPos.x, chunkPos.z)) {
            return;
        }
        LevelChunk chunk = level.getChunk(chunkPos.x, chunkPos.z);
        float current = chunk.getData(ModAttachments.CHUNK_RADIATION);
        setRadiation(level, chunk, chunkPos, current + amount);
    }

    public static void tickLevel(ServerLevel level) {
        Set<ChunkPos> active = activeSet(level);
        if (active.isEmpty()) {
            return;
        }

        List<ChunkPos> snapshot = new ArrayList<>(active);
        Map<ChunkPos, Float> deltas = new HashMap<>();
        Set<ChunkPos> touched = new HashSet<>();

        for (ChunkPos pos : snapshot) {
            if (!level.hasChunk(pos.x, pos.z)) {
                continue;
            }
            LevelChunk chunk = level.getChunk(pos.x, pos.z);
            float current = chunk.getData(ModAttachments.CHUNK_RADIATION);
            if (current < MIN_RAD) {
                active.remove(pos);
                if (current != 0.0f) {
                    chunk.setData(ModAttachments.CHUNK_RADIATION, 0.0f);
                }
                continue;
            }

            float diffusedTotal = 0.0f;
            for (int i = 0; i < 4; i++) {
                ChunkPos neighbor = new ChunkPos(pos.x + NEIGHBOR_DX[i], pos.z + NEIGHBOR_DZ[i]);
                if (!level.hasChunk(neighbor.x, neighbor.z)) {
                    continue;
                }
                LevelChunk neighborChunk = level.getChunk(neighbor.x, neighbor.z);
                float neighborRad = neighborChunk.getData(ModAttachments.CHUNK_RADIATION);
                if (current > neighborRad) {
                    float flow = (current - neighborRad) * DIFFUSION_FRACTION;
                    if (flow > 0.0f) {
                        deltas.merge(neighbor, flow, Float::sum);
                        touched.add(neighbor);
                        diffusedTotal += flow;
                    }
                }
            }

            float after = (current - diffusedTotal) * DECAY_FACTOR;
            deltas.merge(pos, after - current, Float::sum);
            touched.add(pos);
        }

        for (ChunkPos pos : touched) {
            if (!level.hasChunk(pos.x, pos.z)) {
                continue;
            }
            LevelChunk chunk = level.getChunk(pos.x, pos.z);
            float updated = chunk.getData(ModAttachments.CHUNK_RADIATION) + deltas.getOrDefault(pos, 0.0f);
            setRadiation(level, chunk, pos, updated);
        }
    }

    public static void clearLevel(ResourceKey<Level> dimension) {
        ACTIVE_CHUNKS.remove(dimension);
    }
}

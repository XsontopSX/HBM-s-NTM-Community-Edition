package com.hbm.explosion;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class NuclearExplosionManager {
    private static final List<NuclearExplosionTask> ACTIVE_TASKS = new ArrayList<>();

    public static void trigger(ServerLevel level, BlockPos center, int radius,
                               float radiationAmount, boolean incendiary, boolean fallout) {
        ACTIVE_TASKS.add(new NuclearExplosionTask(level, center, radius, radiationAmount, incendiary, fallout));
    }

    @SubscribeEvent
    public void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel serverLevel) || ACTIVE_TASKS.isEmpty()) {
            return;
        }
        Iterator<NuclearExplosionTask> it = ACTIVE_TASKS.iterator();
        while (it.hasNext()) {
            NuclearExplosionTask task = it.next();
            if (task.getLevel() != serverLevel) continue;
            if (task.tick()) {
                it.remove();
            }
        }
    }
}

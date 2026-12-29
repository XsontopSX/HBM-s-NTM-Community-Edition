package com.hbm.registry;

import com.hbm.HbmMod;
import com.hbm.entity.BallisticMissileEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, HbmMod.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<BallisticMissileEntity>> BALLISTIC_MISSILE =
            ENTITIES.register(
                    "ballistic_missile",
                    () -> EntityType.Builder.of(BallisticMissileEntity::new, MobCategory.MISC)
                            .sized(0.8f, 2.5f)
                            .clientTrackingRange(16)
                            .updateInterval(1)
                            .build("ballistic_missile")
            );

    private ModEntities() {
    }
}

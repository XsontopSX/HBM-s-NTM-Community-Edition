package com.hbm.registry;

import com.hbm.HbmMod;
import com.mojang.serialization.Codec;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, HbmMod.MOD_ID);

    public static final Supplier<AttachmentType<Float>> CHUNK_RADIATION = ATTACHMENT_TYPES.register(
            "chunk_radiation",
            () -> AttachmentType.builder(() -> 0.0f)
                    .serialize(Codec.FLOAT)
                    .build()
    );

    // Deliberately no copyOnDeath(): dying resets player radiation contamination like in HBM 1.7.10.
    public static final Supplier<AttachmentType<Float>> ENTITY_RADIATION = ATTACHMENT_TYPES.register(
            "entity_radiation",
            () -> AttachmentType.builder(() -> 0.0f)
                    .serialize(Codec.FLOAT)
                    .build()
    );

    private ModAttachments() {
    }
}

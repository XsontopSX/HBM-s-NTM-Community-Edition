package com.hbm.network;

import com.hbm.HbmMod;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record RadiationSyncPayload(float chunkRad, float playerRad) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<RadiationSyncPayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(HbmMod.MOD_ID, "radiation_sync"));

    public static final StreamCodec<ByteBuf, RadiationSyncPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT,
            RadiationSyncPayload::chunkRad,
            ByteBufCodecs.FLOAT,
            RadiationSyncPayload::playerRad,
            RadiationSyncPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

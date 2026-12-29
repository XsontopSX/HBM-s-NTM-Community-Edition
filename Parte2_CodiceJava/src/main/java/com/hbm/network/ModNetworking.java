package com.hbm.network;

import com.hbm.radiation.ClientRadiationState;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class ModNetworking {
    private ModNetworking() {
    }

    public static void registerPayloads(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(
                RadiationSyncPayload.TYPE,
                RadiationSyncPayload.STREAM_CODEC,
                ModNetworking::handleRadiationSync
        );
    }

    private static void handleRadiationSync(final RadiationSyncPayload payload, final IPayloadContext context) {
        context.enqueueWork(() -> ClientRadiationState.update(payload.chunkRad(), payload.playerRad()));
    }
}

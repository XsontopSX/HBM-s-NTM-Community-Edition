package com.hbm.radiation;

/**
 * Client-side cache of radiation values synchronized from the server.
 */
public final class ClientRadiationState {
    private static volatile float chunkRad = 0.0f;
    private static volatile float playerRad = 0.0f;

    private ClientRadiationState() {
    }

    public static void update(float newChunkRad, float newPlayerRad) {
        chunkRad = newChunkRad;
        playerRad = newPlayerRad;
    }

    public static float getChunkRad() {
        return chunkRad;
    }

    public static float getPlayerRad() {
        return playerRad;
    }
}

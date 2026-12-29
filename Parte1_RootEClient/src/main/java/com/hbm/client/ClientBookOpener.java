package com.hbm.client;

import com.hbm.client.screen.GuideBookScreen;
import net.minecraft.client.Minecraft;

/**
 * Client-only helper so server-side item classes never reference Screen subclasses directly.
 */
public final class ClientBookOpener {
    private ClientBookOpener() {
    }

    public static void openGuideBook() {
        Minecraft.getInstance().setScreen(new GuideBookScreen());
    }
}

package com.hbm.client;

import com.hbm.item.GeigerCounterItem;
import com.hbm.radiation.ClientRadiationState;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;

/**
 * Compact HBM Geiger counter HUD overlay shown when holding/carrying a Geiger counter
 * or when exposed to environmental/body radiation.
 */
public final class RadiationHudOverlay {
    private RadiationHudOverlay() {
    }

    public static void render(GuiGraphics g, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.options.hideGui) {
            return;
        }

        float chunkRad = ClientRadiationState.getChunkRad();
        float playerRad = ClientRadiationState.getPlayerRad();
        boolean hasGeiger = hasGeigerCounter(player);
        if (!hasGeiger && chunkRad < 0.05f && playerRad < 0.5f) {
            return;
        }

        int x = 8;
        int y = g.guiHeight() - 36;
        int w = 112;
        int h = 28;

        g.fill(x, y, x + w, y + h, 0xAA101010);
        g.fill(x, y, x + w, y + 1, 0xFF555555);
        g.fill(x, y + h - 1, x + w, y + h, 0xFF555555);

        int rateColor = chunkRad >= 50.0f ? 0xFFFF2222 : (chunkRad >= 10.0f ? 0xFFFF8800 : (chunkRad >= 1.0f ? 0xFFFFDD00 : 0xFF44EE44));
        g.drawString(mc.font, String.format("RAD: %.2f /s", chunkRad), x + 5, y + 4, rateColor, false);

        int barX = x + 5;
        int barY = y + 16;
        int barW = w - 10;
        int barH = 7;
        g.fill(barX, barY, barX + barW, barY + barH, 0xFF222222);

        float ratio = Math.max(0.0f, Math.min(1.0f, playerRad / 1000.0f));
        int fillW = (int) (barW * ratio);
        if (fillW > 0) {
            int barColor = playerRad >= 600.0f ? 0xFFCC22FF : (playerRad >= 400.0f ? 0xFFFF2222 : (playerRad >= 200.0f ? 0xFFFFAA00 : 0xFF39D353));
            g.fill(barX, barY, barX + fillW, barY + barH, barColor);
        }
    }

    private static boolean hasGeigerCounter(Player player) {
        if (player.getMainHandItem().getItem() instanceof GeigerCounterItem
                || player.getOffhandItem().getItem() instanceof GeigerCounterItem) {
            return true;
        }
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            if (player.getInventory().getItem(i).getItem() instanceof GeigerCounterItem) {
                return true;
            }
        }
        return false;
    }
}

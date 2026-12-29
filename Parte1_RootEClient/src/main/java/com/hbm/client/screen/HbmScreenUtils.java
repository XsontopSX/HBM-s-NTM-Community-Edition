package com.hbm.client.screen;

import net.minecraft.client.gui.GuiGraphics;

/**
 * Shared procedural rendering helpers for HBM industrial machine GUIs.
 */
public final class HbmScreenUtils {
    private static final int BG_COLOR = 0xFFC6C6C6;
    private static final int BORDER_LIGHT = 0xFFFFFFFF;
    private static final int BORDER_DARK = 0xFF555555;
    private static final int SLOT_BG = 0xFF8B8B8B;
    private static final int SLOT_BORDER_DARK = 0xFF373737;
    private static final int SLOT_BORDER_LIGHT = 0xFFFFFFFF;
    private static final int BAR_BG = 0xFF202020;

    private HbmScreenUtils() {
    }

    public static void drawPanel(GuiGraphics g, int x, int y, int width, int height) {
        g.fill(x, y, x + width, y + height, BG_COLOR);
        g.fill(x, y, x + width - 1, y + 1, BORDER_LIGHT);
        g.fill(x, y, x + 1, y + height - 1, BORDER_LIGHT);
        g.fill(x, y + height - 1, x + width, y + height, BORDER_DARK);
        g.fill(x + width - 1, y, x + width, y + height, BORDER_DARK);
    }

    public static void drawSlot(GuiGraphics g, int x, int y) {
        // Coordinates match Slot(x, y); box is 18x18 around it.
        int sx = x - 1;
        int sy = y - 1;
        g.fill(sx, sy, sx + 18, sy + 18, SLOT_BG);
        g.fill(sx, sy, sx + 17, sy + 1, SLOT_BORDER_DARK);
        g.fill(sx, sy, sx + 1, sy + 17, SLOT_BORDER_DARK);
        g.fill(sx + 1, sy + 17, sx + 18, sy + 18, SLOT_BORDER_LIGHT);
        g.fill(sx + 17, sy + 1, sx + 18, sy + 18, SLOT_BORDER_LIGHT);
    }

    public static void drawPlayerInventorySlots(GuiGraphics g, int leftPos, int topPos) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                drawSlot(g, leftPos + 8 + col * 18, topPos + 84 + row * 18);
            }
        }
        for (int col = 0; col < 9; col++) {
            drawSlot(g, leftPos + 8 + col * 18, topPos + 142);
        }
    }

    public static void drawEnergyBar(GuiGraphics g, int x, int y, int width, int height, int energy, int maxEnergy) {
        g.fill(x - 1, y - 1, x + width + 1, y + height + 1, BORDER_DARK);
        g.fill(x, y, x + width, y + height, BAR_BG);
        if (maxEnergy > 0 && energy > 0) {
            int filled = Math.min(height, (int) ((long) energy * height / maxEnergy));
            int color = energy > maxEnergy / 3 ? 0xFF39D353 : 0xFFFFC107;
            g.fill(x, y + height - filled, x + width, y + height, color);
        }
    }

    public static void drawProgressBar(GuiGraphics g, int x, int y, int width, int height, int progress, int maxProgress) {
        g.fill(x - 1, y - 1, x + width + 1, y + height + 1, BORDER_DARK);
        g.fill(x, y, x + width, y + height, BAR_BG);
        if (maxProgress > 0 && progress > 0) {
            int filled = Math.min(width, progress * width / maxProgress);
            g.fill(x, y, x + filled, y + height, 0xFF33B5E5);
        }
    }

    public static void drawFlame(GuiGraphics g, int x, int y, int width, int height, int burnTime, int burnDuration) {
        g.fill(x - 1, y - 1, x + width + 1, y + height + 1, BORDER_DARK);
        g.fill(x, y, x + width, y + height, BAR_BG);
        if (burnDuration > 0 && burnTime > 0) {
            int filled = Math.min(height, burnTime * height / burnDuration);
            g.fill(x, y + height - filled, x + width, y + height, 0xFFFF6D00);
        }
    }

    public static void drawVerticalBar(GuiGraphics g, int x, int y, int width, int height, int value, int max, int color) {
        g.fill(x - 1, y - 1, x + width + 1, y + height + 1, BORDER_DARK);
        g.fill(x, y, x + width, y + height, BAR_BG);
        if (max > 0 && value > 0) {
            int filled = Math.min(height, (int) ((long) value * height / max));
            g.fill(x, y + height - filled, x + width, y + height, color);
        }
    }
}

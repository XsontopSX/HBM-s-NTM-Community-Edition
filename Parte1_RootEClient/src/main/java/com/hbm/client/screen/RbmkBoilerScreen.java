package com.hbm.client.screen;

import com.hbm.menu.RbmkBoilerMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class RbmkBoilerScreen extends AbstractContainerScreen<RbmkBoilerMenu> {
    public RbmkBoilerScreen(RbmkBoilerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        HbmScreenUtils.drawPanel(g, leftPos, topPos, imageWidth, imageHeight);
        HbmScreenUtils.drawPlayerInventorySlots(g, leftPos, topPos);

        int heat = menu.getHeat();
        int heatColor = heat > 1100 ? 0xFFFF2222 : (heat > 500 ? 0xFFFF8800 : 0xFF39D353);
        HbmScreenUtils.drawVerticalBar(g, leftPos + 24, topPos + 18, 14, 52, heat, menu.getMaxHeat(), heatColor);
        HbmScreenUtils.drawVerticalBar(g, leftPos + 78, topPos + 18, 18, 52, menu.getWater(), menu.getWaterCap(), 0xFF2196F3);
        HbmScreenUtils.drawVerticalBar(g, leftPos + 132, topPos + 18, 18, 52, menu.getSteam(), menu.getSteamCap(), 0xFFE0E0E0);
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
        super.renderLabels(g, mouseX, mouseY);
        g.drawString(font, "T", 28, 72, 0x404040, false);
        g.drawString(font, "H2O", 79, 72, 0x404040, false);
        g.drawString(font, "STM", 132, 72, 0x404040, false);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
        if (isHovering(24, 18, 14, 52, mouseX, mouseY)) {
            g.renderTooltip(font, Component.literal(String.format("%d / %d °C", menu.getHeat(), menu.getMaxHeat())), mouseX, mouseY);
        } else if (isHovering(78, 18, 18, 52, mouseX, mouseY)) {
            g.renderTooltip(font, Component.literal(String.format("Water: %,d / %,d mB", menu.getWater(), menu.getWaterCap())), mouseX, mouseY);
        } else if (isHovering(132, 18, 18, 52, mouseX, mouseY)) {
            g.renderTooltip(font, Component.literal(String.format("Steam: %,d / %,d mB", menu.getSteam(), menu.getSteamCap())), mouseX, mouseY);
        }
    }
}

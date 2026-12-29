package com.hbm.client.screen;

import com.hbm.menu.SteamTurbineMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class SteamTurbineScreen extends AbstractContainerScreen<SteamTurbineMenu> {
    public SteamTurbineScreen(SteamTurbineMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        HbmScreenUtils.drawPanel(g, leftPos, topPos, imageWidth, imageHeight);
        HbmScreenUtils.drawPlayerInventorySlots(g, leftPos, topPos);

        HbmScreenUtils.drawVerticalBar(g, leftPos + 36, topPos + 18, 22, 52, menu.getSteam(), menu.getSteamCap(), 0xFFE0E0E0);
        HbmScreenUtils.drawEnergyBar(g, leftPos + 118, topPos + 18, 22, 52, menu.getEnergy(), menu.getMaxEnergy());
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
        super.renderLabels(g, mouseX, mouseY);
        g.drawString(font, "STM", 39, 72, 0x404040, false);
        g.drawString(font, "->", 82, 40, 0x404040, false);
        g.drawString(font, "HE", 124, 72, 0x404040, false);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
        if (isHovering(36, 18, 22, 52, mouseX, mouseY)) {
            g.renderTooltip(font, Component.literal(String.format("Steam: %,d / %,d mB", menu.getSteam(), menu.getSteamCap())), mouseX, mouseY);
        } else if (isHovering(118, 18, 22, 52, mouseX, mouseY)) {
            g.renderTooltip(font, Component.literal(String.format("%,d / %,d HE", menu.getEnergy(), menu.getMaxEnergy())), mouseX, mouseY);
        }
    }
}

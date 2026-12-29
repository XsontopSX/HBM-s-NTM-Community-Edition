package com.hbm.client.screen;

import com.hbm.menu.LaunchPadMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class LaunchPadScreen extends AbstractContainerScreen<LaunchPadMenu> {
    public LaunchPadScreen(LaunchPadMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        HbmScreenUtils.drawPanel(g, leftPos, topPos, imageWidth, imageHeight);
        HbmScreenUtils.drawSlot(g, leftPos + 62, topPos + 35);
        HbmScreenUtils.drawSlot(g, leftPos + 104, topPos + 35);
        HbmScreenUtils.drawPlayerInventorySlots(g, leftPos, topPos);
        HbmScreenUtils.drawEnergyBar(g, leftPos + 16, topPos + 16, 14, 52, menu.getEnergy(), menu.getMaxEnergy());
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
        super.renderLabels(g, mouseX, mouseY);
        g.drawString(font, "MSL", 61, 56, 0x404040, false);
        g.drawString(font, "TGT", 103, 56, 0x404040, false);
        g.drawString(font, "50k HE", 130, 38, menu.getEnergy() >= 50000 ? 0x008800 : 0xAA0000, false);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
        if (isHovering(16, 16, 14, 52, mouseX, mouseY)) {
            g.renderTooltip(font, Component.literal(String.format("%,d / %,d HE", menu.getEnergy(), menu.getMaxEnergy())), mouseX, mouseY);
        }
    }
}

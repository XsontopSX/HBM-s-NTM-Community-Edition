package com.hbm.client.screen;

import com.hbm.menu.CoalGeneratorMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CoalGeneratorScreen extends AbstractContainerScreen<CoalGeneratorMenu> {
    public CoalGeneratorScreen(CoalGeneratorMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        HbmScreenUtils.drawPanel(g, leftPos, topPos, imageWidth, imageHeight);
        HbmScreenUtils.drawSlot(g, leftPos + 80, topPos + 46);
        HbmScreenUtils.drawPlayerInventorySlots(g, leftPos, topPos);

        HbmScreenUtils.drawFlame(g, leftPos + 81, topPos + 27, 14, 14, menu.getBurnTime(), menu.getBurnDuration());
        HbmScreenUtils.drawEnergyBar(g, leftPos + 148, topPos + 16, 14, 52, menu.getEnergy(), menu.getMaxEnergy());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
        if (isHovering(148, 16, 14, 52, mouseX, mouseY)) {
            g.renderTooltip(font, Component.literal(String.format("%,d / %,d HE", menu.getEnergy(), menu.getMaxEnergy())), mouseX, mouseY);
        }
    }
}

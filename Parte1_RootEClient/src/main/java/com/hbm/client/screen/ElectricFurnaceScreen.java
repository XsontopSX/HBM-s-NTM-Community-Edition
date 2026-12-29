package com.hbm.client.screen;

import com.hbm.menu.ElectricFurnaceMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class ElectricFurnaceScreen extends AbstractContainerScreen<ElectricFurnaceMenu> {
    public ElectricFurnaceScreen(ElectricFurnaceMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        HbmScreenUtils.drawPanel(g, leftPos, topPos, imageWidth, imageHeight);
        HbmScreenUtils.drawSlot(g, leftPos + 56, topPos + 35);
        HbmScreenUtils.drawSlot(g, leftPos + 116, topPos + 35);
        HbmScreenUtils.drawPlayerInventorySlots(g, leftPos, topPos);

        HbmScreenUtils.drawEnergyBar(g, leftPos + 14, topPos + 16, 14, 52, menu.getEnergy(), menu.getMaxEnergy());
        HbmScreenUtils.drawProgressBar(g, leftPos + 82, topPos + 39, 24, 8, menu.getProgress(), menu.getMaxProgress());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
        if (isHovering(14, 16, 14, 52, mouseX, mouseY)) {
            g.renderTooltip(font, Component.literal(String.format("%,d / %,d HE", menu.getEnergy(), menu.getMaxEnergy())), mouseX, mouseY);
        }
    }
}

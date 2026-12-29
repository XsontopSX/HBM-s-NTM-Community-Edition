package com.hbm.client.screen;

import com.hbm.menu.BlastFurnaceMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class BlastFurnaceScreen extends AbstractContainerScreen<BlastFurnaceMenu> {
    public BlastFurnaceScreen(BlastFurnaceMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        HbmScreenUtils.drawPanel(g, leftPos, topPos, imageWidth, imageHeight);
        HbmScreenUtils.drawSlot(g, leftPos + 44, topPos + 17);
        HbmScreenUtils.drawSlot(g, leftPos + 66, topPos + 17);
        HbmScreenUtils.drawSlot(g, leftPos + 55, topPos + 53);
        HbmScreenUtils.drawSlot(g, leftPos + 116, topPos + 35);
        HbmScreenUtils.drawPlayerInventorySlots(g, leftPos, topPos);

        HbmScreenUtils.drawFlame(g, leftPos + 56, topPos + 37, 14, 13, menu.getBurnTime(), menu.getBurnDuration());
        HbmScreenUtils.drawProgressBar(g, leftPos + 88, topPos + 39, 24, 8, menu.getProgress(), menu.getMaxProgress());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
    }
}

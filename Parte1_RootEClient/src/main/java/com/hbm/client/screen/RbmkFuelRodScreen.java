package com.hbm.client.screen;

import com.hbm.menu.RbmkFuelRodMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class RbmkFuelRodScreen extends AbstractContainerScreen<RbmkFuelRodMenu> {
    public RbmkFuelRodScreen(RbmkFuelRodMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        HbmScreenUtils.drawPanel(g, leftPos, topPos, imageWidth, imageHeight);
        HbmScreenUtils.drawSlot(g, leftPos + 80, topPos + 35);
        HbmScreenUtils.drawPlayerInventorySlots(g, leftPos, topPos);

        int heat = menu.getHeat();
        int maxHeat = menu.getMeltdownTemp();
        int heatColor = heat > 1100 ? 0xFFFF2222 : (heat > 500 ? 0xFFFF8800 : 0xFF39D353);
        HbmScreenUtils.drawVerticalBar(g, leftPos + 20, topPos + 18, 14, 52, heat, maxHeat, heatColor);
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
        super.renderLabels(g, mouseX, mouseY);
        g.drawString(font, String.format("Heat: %d°C", menu.getHeat()), 104, 24, 0x404040, false);
        g.drawString(font, String.format("Flux: %.1f", menu.getFlux()), 104, 38, 0x404040, false);
        g.drawString(font, String.format("Fuel: %d%%", menu.getFuelPercent()), 104, 52, 0x404040, false);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
        if (isHovering(20, 18, 14, 52, mouseX, mouseY)) {
            g.renderTooltip(font, Component.literal(String.format("%d / %d °C", menu.getHeat(), menu.getMeltdownTemp())), mouseX, mouseY);
        }
    }
}

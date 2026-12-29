package com.hbm.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class RbmkFuelItem extends Item {
    private final double reactivity;
    private final double selfRate;
    private final double heatPerFlux;
    private final float radPerSecond;
    private final int maxYield;

    public RbmkFuelItem(double reactivity, double selfRate, double heatPerFlux, float radPerSecond, int maxYield) {
        super(new Item.Properties().stacksTo(1).durability(maxYield));
        this.reactivity = reactivity;
        this.selfRate = selfRate;
        this.heatPerFlux = heatPerFlux;
        this.radPerSecond = radPerSecond;
        this.maxYield = maxYield;
    }

    public double getReactivity() { return reactivity; }
    public double getSelfRate() { return selfRate; }
    public double getHeatPerFlux() { return heatPerFlux; }
    public float getRadPerSecond() { return radPerSecond; }
    public int getMaxYield() { return maxYield; }

    public int getRemainingPercent(ItemStack stack) {
        if (maxYield <= 0) return 0;
        return Math.max(0, Math.min(100, (int) (((long) (maxYield - stack.getDamageValue()) * 100L) / maxYield)));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal(String.format("Fuel Remaining: %d%%", getRemainingPercent(stack)))
                .withStyle(ChatFormatting.GREEN));
        tooltip.add(Component.literal(String.format("Reactivity: %.1fx | Self-Rate: %.1f", reactivity, selfRate))
                .withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.literal(String.format("Heat/Flux: %.1f | Rad: %.1f RAD/s", heatPerFlux, radPerSecond))
                .withStyle(radPerSecond >= 1.0f ? ChatFormatting.RED : ChatFormatting.YELLOW));
    }
}

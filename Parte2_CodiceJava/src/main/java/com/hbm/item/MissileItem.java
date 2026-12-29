package com.hbm.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class MissileItem extends Item {
    public enum MissileType {
        HE(16, 0.0f, false, false, "High-Explosive"),
        INCENDIARY(20, 0.0f, true, false, "Incendiary"),
        NUCLEAR(38, 350.0f, true, true, "Nuclear");

        public final int radius;
        public final float radiation;
        public final boolean incendiary;
        public final boolean fallout;
        public final String label;

        MissileType(int radius, float radiation, boolean incendiary, boolean fallout, String label) {
            this.radius = radius;
            this.radiation = radiation;
            this.incendiary = incendiary;
            this.fallout = fallout;
            this.label = label;
        }

        public static MissileType byOrdinal(int ordinal) {
            MissileType[] values = values();
            if (ordinal < 0 || ordinal >= values.length) return HE;
            return values[ordinal];
        }
    }

    private final MissileType missileType;

    public MissileItem(MissileType missileType, Properties properties) {
        super(properties);
        this.missileType = missileType;
    }

    public MissileType getMissileType() {
        return missileType;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Warhead: " + missileType.label + " (Radius " + missileType.radius + ")")
                .withStyle(missileType == MissileType.NUCLEAR ? ChatFormatting.RED : ChatFormatting.YELLOW));
        if (missileType.radiation > 0.0f) {
            tooltip.add(Component.literal(String.format("Fallout: %.0f RAD", missileType.radiation))
                    .withStyle(ChatFormatting.GREEN));
        }
    }
}

package com.hbm.item;

import com.hbm.registry.ModAttachments;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class RadAwayItem extends Item {
    private final float radCure;

    public RadAwayItem(float radCure, Properties properties) {
        super(properties);
        this.radCure = radCure;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        if (!level.isClientSide) {
            float current = player.getData(ModAttachments.ENTITY_RADIATION);
            if (current <= 0.0f) {
                player.sendSystemMessage(Component.literal("No radiation contamination detected.")
                        .withStyle(ChatFormatting.GRAY));
                return InteractionResultHolder.fail(stack);
            }
            float updated = Math.max(0.0f, current - radCure);
            player.setData(ModAttachments.ENTITY_RADIATION, updated);
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            player.sendSystemMessage(Component.literal(String.format("RadAway injected! Removed %.0f RAD (remaining: %.2f RAD)", Math.min(current, radCure), updated))
                    .withStyle(ChatFormatting.GREEN));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}

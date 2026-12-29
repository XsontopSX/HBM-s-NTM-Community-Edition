package com.hbm.item;

import com.hbm.registry.ModDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;

import java.util.List;

public class DesignatorItem extends Item {
    public DesignatorItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        BlockPos pos = context.getClickedPos();
        if (!context.getLevel().isClientSide && player != null) {
            context.getItemInHand().set(ModDataComponents.LINKED_POS.get(), pos.immutable());
            player.sendSystemMessage(Component.literal("Target locked: [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]")
                    .withStyle(ChatFormatting.GREEN));
        }
        return InteractionResult.sidedSuccess(context.getLevel().isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        BlockPos pos = stack.get(ModDataComponents.LINKED_POS.get());
        if (pos != null) {
            tooltip.add(Component.literal("Target: [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]")
                    .withStyle(ChatFormatting.GREEN));
        } else {
            tooltip.add(Component.literal("Right-Click any block to lock target coordinates")
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}

package com.hbm.item;

import com.hbm.block.LaunchPadBlock;
import com.hbm.block.NuclearBombBlock;
import com.hbm.registry.ModDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.List;

public class DetonatorItem extends Item {
    public DetonatorItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null || !player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Block block = level.getBlockState(pos).getBlock();
        if (block instanceof NuclearBombBlock || block instanceof LaunchPadBlock) {
            if (!level.isClientSide) {
                context.getItemInHand().set(ModDataComponents.LINKED_POS.get(), pos.immutable());
                player.sendSystemMessage(Component.literal("Detonator linked to [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]")
                        .withStyle(ChatFormatting.YELLOW));
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        if (!level.isClientSide && level instanceof ServerLevel serverLevel) {
            BlockPos target = stack.get(ModDataComponents.LINKED_POS.get());
            if (target == null) {
                player.sendSystemMessage(Component.literal("No target linked! Shift+Right-Click a bomb or launch pad.")
                        .withStyle(ChatFormatting.GRAY));
                return InteractionResultHolder.fail(stack);
            }
            if (!serverLevel.isLoaded(target)) {
                player.sendSystemMessage(Component.literal("Linked chunk is not loaded.")
                        .withStyle(ChatFormatting.RED));
                return InteractionResultHolder.fail(stack);
            }
            Block block = serverLevel.getBlockState(target).getBlock();
            if (block instanceof NuclearBombBlock bomb) {
                bomb.detonate(serverLevel, target);
                player.sendSystemMessage(Component.literal("Detonation signal sent!").withStyle(ChatFormatting.DARK_RED));
                return InteractionResultHolder.success(stack);
            } else if (block instanceof LaunchPadBlock pad) {
                pad.triggerLaunch(serverLevel, target, player);
                return InteractionResultHolder.success(stack);
            } else {
                player.sendSystemMessage(Component.literal("No valid bomb or launch pad at linked position.")
                        .withStyle(ChatFormatting.RED));
                return InteractionResultHolder.fail(stack);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        BlockPos pos = stack.get(ModDataComponents.LINKED_POS.get());
        if (pos != null) {
            tooltip.add(Component.literal("Linked: [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]")
                    .withStyle(ChatFormatting.YELLOW));
        } else {
            tooltip.add(Component.literal("Shift+Right-Click bomb or launch pad to link")
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}

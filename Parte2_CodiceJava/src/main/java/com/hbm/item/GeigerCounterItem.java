package com.hbm.item;

import com.hbm.radiation.ChunkRadiationManager;
import com.hbm.radiation.RadiationEvents;
import com.hbm.registry.ModAttachments;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class GeigerCounterItem extends Item {
    public GeigerCounterItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        if (!level.isClientSide) {
            float chunkRad = ChunkRadiationManager.getRadiation(level, player.blockPosition());
            float invRad = RadiationEvents.getInventoryRadiation(player);
            float protection = RadiationEvents.getPlayerRadResistance(player);
            float playerRad = player.getData(ModAttachments.ENTITY_RADIATION);

            player.sendSystemMessage(Component.literal("===== GEIGER COUNTER =====").withStyle(ChatFormatting.GOLD));
            player.sendSystemMessage(Component.literal(String.format("Current Chunk Radiation: %.2f RAD/s", chunkRad))
                    .withStyle(radColor(chunkRad)));
            player.sendSystemMessage(Component.literal(String.format("Inventory Radiation: %.2f RAD/s", invRad))
                    .withStyle(radColor(invRad)));
            player.sendSystemMessage(Component.literal(String.format("Hazmat Protection: %.0f%%", protection * 100.0f))
                    .withStyle(protection >= 0.90f ? ChatFormatting.AQUA : ChatFormatting.GRAY));
            player.sendSystemMessage(Component.literal(String.format("Player Contamination: %.2f RAD", playerRad))
                    .withStyle(playerRad > 200.0f ? ChatFormatting.RED : ChatFormatting.GREEN));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    private static ChatFormatting radColor(float rad) {
        if (rad >= 50.0f) return ChatFormatting.DARK_RED;
        if (rad >= 10.0f) return ChatFormatting.RED;
        if (rad >= 1.0f) return ChatFormatting.YELLOW;
        return ChatFormatting.GREEN;
    }
}

package com.hbm.radiation;

import com.hbm.item.RbmkFuelItem;
import com.hbm.network.RadiationSyncPayload;
import com.hbm.registry.ModAttachments;
import com.hbm.registry.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

public final class RadiationEvents {
    private static final float NATURAL_DECAY = 0.05f;
    private static final float LETHAL_RAD = 1000.0f;

    public static float getPlayerRadResistance(Player player) {
        float resistance = 0.0f;
        var head = player.getItemBySlot(EquipmentSlot.HEAD);
        var chest = player.getItemBySlot(EquipmentSlot.CHEST);
        var legs = player.getItemBySlot(EquipmentSlot.LEGS);
        var feet = player.getItemBySlot(EquipmentSlot.FEET);

        if (head.is(ModItems.HAZMAT_PAA_HELMET.get())) resistance += 0.24f;
        else if (head.is(ModItems.HAZMAT_HELMET.get())) resistance += 0.20f;

        if (chest.is(ModItems.HAZMAT_PAA_CHESTPLATE.get())) resistance += 0.38f;
        else if (chest.is(ModItems.HAZMAT_CHESTPLATE.get())) resistance += 0.35f;

        if (legs.is(ModItems.HAZMAT_PAA_LEGGINGS.get())) resistance += 0.27f;
        else if (legs.is(ModItems.HAZMAT_LEGGINGS.get())) resistance += 0.25f;

        if (feet.is(ModItems.HAZMAT_PAA_BOOTS.get())) resistance += 0.21f;
        else if (feet.is(ModItems.HAZMAT_BOOTS.get())) resistance += 0.20f;

        boolean fullPaa = head.is(ModItems.HAZMAT_PAA_HELMET.get())
                && chest.is(ModItems.HAZMAT_PAA_CHESTPLATE.get())
                && legs.is(ModItems.HAZMAT_PAA_LEGGINGS.get())
                && feet.is(ModItems.HAZMAT_PAA_BOOTS.get());
        return Math.min(fullPaa ? 0.99f : 0.95f, resistance);
    }

    public static float getInventoryRadiation(Player player) {
        float total = 0.0f;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.isEmpty()) continue;
            int count = stack.getCount();
            if (stack.is(ModItems.NUCLEAR_WASTE.get())) {
                total += 2.0f * count;
            } else if (stack.is(ModItems.PLUTONIUM_INGOT.get())) {
                total += 1.5f * count;
            } else if (stack.is(ModItems.URANIUM_BLOCK_ITEM.get())) {
                total += 0.5f * count;
            } else if (stack.getItem() instanceof RbmkFuelItem fuel) {
                total += fuel.getRadPerSecond() * count;
            }
        }
        return total;
    }

    @SubscribeEvent
    public void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel serverLevel)) {
            return;
        }
        if (serverLevel.getGameTime() % 20L != 0L) {
            return;
        }

        ChunkRadiationManager.tickLevel(serverLevel);

        for (ServerPlayer player : serverLevel.players()) {
            float chunkRad = ChunkRadiationManager.getRadiation(serverLevel, player.blockPosition());
            float invRad = getInventoryRadiation(player);
            float resistance = getPlayerRadResistance(player);
            float effectiveRad = (chunkRad + invRad) * (1.0f - resistance);
            float playerRad = player.getData(ModAttachments.ENTITY_RADIATION);

            if (!player.isCreative() && !player.isSpectator()) {
                if (effectiveRad > 0.0f) {
                    playerRad += effectiveRad;
                } else if (playerRad > 0.0f) {
                    playerRad = Math.max(0.0f, playerRad - NATURAL_DECAY);
                }
                playerRad = Math.min(LETHAL_RAD, playerRad);
                player.setData(ModAttachments.ENTITY_RADIATION, playerRad);
                applyRadiationSickness(player, playerRad);
            }

            PacketDistributor.sendToPlayer(player, new RadiationSyncPayload(chunkRad + invRad, playerRad));
        }
    }

    @SubscribeEvent
    public void onLevelUnload(LevelEvent.Unload event) {
        if (event.getLevel() instanceof ServerLevel serverLevel) {
            ChunkRadiationManager.clearLevel(serverLevel.dimension());
        }
    }

    private static void applyRadiationSickness(ServerPlayer player, float rad) {
        if (rad >= LETHAL_RAD) {
            player.hurt(player.damageSources().magic(), 100.0f);
        } else if (rad > 600.0f) {
            player.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 1, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, false, true));
        } else if (rad > 400.0f) {
            player.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.HUNGER, 100, 1, false, true));
        } else if (rad > 200.0f) {
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 120, 0, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0, false, true));
        }
    }
}

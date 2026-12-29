package com.hbm.block;

import com.hbm.block.entity.EnergyBatteryBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import javax.annotation.Nullable;

public class EnergyBatteryBlock extends BaseEntityBlock {
    public static final MapCodec<EnergyBatteryBlock> CODEC = simpleCodec(EnergyBatteryBlock::new);

    public EnergyBatteryBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new EnergyBatteryBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof EnergyBatteryBlockEntity battery) {
            long stored = battery.getEnergyStorage().getEnergyHE();
            long max = battery.getEnergyStorage().getMaxEnergyHE();
            player.sendSystemMessage(Component.literal(String.format("HE: %,d / %,d", stored, max))
                    .withStyle(ChatFormatting.YELLOW));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}

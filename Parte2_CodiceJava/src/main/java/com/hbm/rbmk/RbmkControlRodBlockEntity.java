package com.hbm.rbmk;

import com.hbm.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class RbmkControlRodBlockEntity extends RbmkColumnBlockEntity {
    // 0.0 = fully inserted (0% flux passes), 1.0 = fully withdrawn (100% flux passes)
    private double withdrawalLevel = 0.0;

    public RbmkControlRodBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.RBMK_CONTROL_ROD_BE.get(), pos, blockState);
    }

    public double getWithdrawalLevel() {
        return withdrawalLevel;
    }

    public void setWithdrawalLevel(double level) {
        this.withdrawalLevel = Math.max(0.0, Math.min(1.0, level));
        setChanged();
    }

    public void adjustLevel(double delta) {
        double next = withdrawalLevel + delta;
        if (next > 1.001) {
            next = 0.0;
        } else if (next < -0.001) {
            next = 1.0;
        }
        setWithdrawalLevel(Math.round(next * 4.0) / 4.0);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, RbmkControlRodBlockEntity be) {
        if (!(level instanceof ServerLevel serverLevel)) return;
        if (serverLevel.hasNeighborSignal(pos) && be.withdrawalLevel > 0.0) {
            be.setWithdrawalLevel(0.0); // Automatic SCRAM
        }
        be.diffuseHeat(serverLevel);
    }

    @Override
    public String getColumnName() {
        return "RBMK Control Rod";
    }

    @Override
    public String getTelemetryLine() {
        return String.format("%s | Withdrawal: %.0f%% | Temp: %.1f°C", getColumnName(), withdrawalLevel * 100.0, heat);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putDouble("Withdrawal", withdrawalLevel);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        withdrawalLevel = Math.max(0.0, Math.min(1.0, tag.getDouble("Withdrawal")));
    }
}

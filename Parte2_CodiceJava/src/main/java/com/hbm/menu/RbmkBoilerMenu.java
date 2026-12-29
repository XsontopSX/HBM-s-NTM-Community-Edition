package com.hbm.menu;

import com.hbm.rbmk.RbmkBoilerBlockEntity;
import com.hbm.rbmk.RbmkColumnBlockEntity;
import com.hbm.registry.ModBlocks;
import com.hbm.registry.ModMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class RbmkBoilerMenu extends AbstractContainerMenu {
    private final RbmkBoilerBlockEntity blockEntity;
    private final ContainerData data;

    public RbmkBoilerMenu(int containerId, Inventory playerInv, FriendlyByteBuf extraData) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(4));
    }

    public RbmkBoilerMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(ModMenuTypes.RBMK_BOILER_MENU.get(), containerId);
        this.blockEntity = (RbmkBoilerBlockEntity) entity;
        this.data = data;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }

        addDataSlots(data);
    }

    public int getHeat() { return data.get(0); }
    public int getMaxHeat() { return (int) RbmkColumnBlockEntity.MELTDOWN_TEMP; }
    public int getWater() { return data.get(1); }
    public int getWaterCap() { return RbmkBoilerBlockEntity.WATER_CAPACITY; }
    public int getSteam() { return data.get(2); }
    public int getSteamCap() { return Math.max(1, data.get(3)); }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()),
                player, ModBlocks.RBMK_BOILER.get());
    }
}

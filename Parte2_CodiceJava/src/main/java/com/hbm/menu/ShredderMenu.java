package com.hbm.menu;

import com.hbm.block.entity.ShredderBlockEntity;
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
import net.neoforged.neoforge.items.SlotItemHandler;

public class ShredderMenu extends AbstractContainerMenu {
    private static final int MACHINE_SLOTS = 4;

    private final ShredderBlockEntity blockEntity;
    private final ContainerData data;

    public ShredderMenu(int containerId, Inventory playerInv, FriendlyByteBuf extraData) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(4));
    }

    public ShredderMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(ModMenuTypes.SHREDDER_MENU.get(), containerId);
        this.blockEntity = (ShredderBlockEntity) entity;
        this.data = data;

        this.addSlot(new SlotItemHandler(blockEntity.getItems(), ShredderBlockEntity.SLOT_INPUT, 44, 35));
        this.addSlot(new SlotItemHandler(blockEntity.getItems(), ShredderBlockEntity.SLOT_BLADE_LEFT, 71, 17) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return ShredderBlockEntity.isBlade(stack);
            }
        });
        this.addSlot(new SlotItemHandler(blockEntity.getItems(), ShredderBlockEntity.SLOT_BLADE_RIGHT, 71, 53) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return ShredderBlockEntity.isBlade(stack);
            }
        });
        this.addSlot(new SlotItemHandler(blockEntity.getItems(), ShredderBlockEntity.SLOT_OUTPUT, 126, 35) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });

        addPlayerInventory(playerInv);
        addDataSlots(data);
    }

    public int getProgress() { return data.get(0); }
    public int getMaxProgress() { return Math.max(1, data.get(1)); }
    public int getEnergy() { return data.get(2); }
    public int getMaxEnergy() { return Math.max(1, data.get(3)); }

    private void addPlayerInventory(Inventory playerInv) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack copy = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack stack = slot.getItem();
            copy = stack.copy();
            if (index < MACHINE_SLOTS) {
                if (!this.moveItemStackTo(stack, MACHINE_SLOTS, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (ShredderBlockEntity.isBlade(stack)) {
                if (!this.moveItemStackTo(stack, ShredderBlockEntity.SLOT_BLADE_LEFT, ShredderBlockEntity.SLOT_OUTPUT, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(stack, ShredderBlockEntity.SLOT_INPUT, ShredderBlockEntity.SLOT_INPUT + 1, false)) {
                return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()),
                player, ModBlocks.SHREDDER.get());
    }
}

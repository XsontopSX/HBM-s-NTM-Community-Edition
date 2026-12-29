package com.hbm.menu;

import com.hbm.block.entity.LaunchPadBlockEntity;
import com.hbm.item.DesignatorItem;
import com.hbm.item.MissileItem;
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

public class LaunchPadMenu extends AbstractContainerMenu {
    private static final int MACHINE_SLOTS = 2;

    private final LaunchPadBlockEntity blockEntity;
    private final ContainerData data;

    public LaunchPadMenu(int containerId, Inventory playerInv, FriendlyByteBuf extraData) {
        this(containerId, playerInv, playerInv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(2));
    }

    public LaunchPadMenu(int containerId, Inventory playerInv, BlockEntity entity, ContainerData data) {
        super(ModMenuTypes.LAUNCH_PAD_MENU.get(), containerId);
        this.blockEntity = (LaunchPadBlockEntity) entity;
        this.data = data;

        this.addSlot(new SlotItemHandler(blockEntity.getItems(), LaunchPadBlockEntity.SLOT_MISSILE, 62, 35) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof MissileItem;
            }
        });
        this.addSlot(new SlotItemHandler(blockEntity.getItems(), LaunchPadBlockEntity.SLOT_DESIGNATOR, 104, 35) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof DesignatorItem;
            }
        });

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

    public int getEnergy() { return data.get(0); }
    public int getMaxEnergy() { return Math.max(1, data.get(1)); }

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
            } else if (stack.getItem() instanceof MissileItem) {
                if (!this.moveItemStackTo(stack, 0, 1, false)) return ItemStack.EMPTY;
            } else if (stack.getItem() instanceof DesignatorItem) {
                if (!this.moveItemStackTo(stack, 1, 2, false)) return ItemStack.EMPTY;
            } else {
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
                player, ModBlocks.LAUNCH_PAD.get());
    }
}

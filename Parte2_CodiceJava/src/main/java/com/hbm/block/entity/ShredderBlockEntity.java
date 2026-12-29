package com.hbm.block.entity;

import com.hbm.api.energy.HbmEnergyStorage;
import com.hbm.block.ShredderBlock;
import com.hbm.menu.ShredderMenu;
import com.hbm.recipe.ShredderRecipes;
import com.hbm.registry.ModBlockEntities;
import com.hbm.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class ShredderBlockEntity extends BlockEntity implements MenuProvider {
    public static final int SLOT_INPUT = 0;
    public static final int SLOT_BLADE_LEFT = 1;
    public static final int SLOT_BLADE_RIGHT = 2;
    public static final int SLOT_OUTPUT = 3;

    public static final long CAPACITY = 100_000L;
    public static final long MAX_RECEIVE = 10_000L;
    public static final long HE_PER_TICK = 30L;
    public static final int MAX_PROGRESS = 80;

    private final ItemStackHandler items = new ItemStackHandler(4) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private final HbmEnergyStorage energyStorage = new HbmEnergyStorage(CAPACITY, MAX_RECEIVE, 0L, this::setChanged);
    private int progress;

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> progress;
                case 1 -> MAX_PROGRESS;
                case 2 -> (int) Math.min(Integer.MAX_VALUE, energyStorage.getEnergyHE());
                case 3 -> (int) Math.min(Integer.MAX_VALUE, energyStorage.getMaxEnergyHE());
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 2 -> energyStorage.setEnergyHE(value);
                default -> {}
            }
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public ShredderBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.SHREDDER_BE.get(), pos, blockState);
    }

    public ItemStackHandler getItems() {
        return items;
    }

    public HbmEnergyStorage getEnergyStorage() {
        return energyStorage;
    }

    public ContainerData getData() {
        return data;
    }

    public static boolean isBlade(ItemStack stack) {
        return !stack.isEmpty() && (stack.is(ModItems.TITANIUM_BLADE.get()) || stack.is(ModItems.TUNGSTEN_BLADE.get()));
    }

    public void dropContents() {
        if (level == null) {
            return;
        }
        SimpleContainer container = new SimpleContainer(items.getSlots());
        for (int i = 0; i < items.getSlots(); i++) {
            container.setItem(i, items.getStackInSlot(i));
        }
        Containers.dropContents(level, worldPosition, container);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ShredderBlockEntity be) {
        boolean working = false;
        boolean dirty = false;

        boolean hasBlades = isBlade(be.items.getStackInSlot(SLOT_BLADE_LEFT))
                && isBlade(be.items.getStackInSlot(SLOT_BLADE_RIGHT));
        ShredderRecipes.ShredRecipe recipe = ShredderRecipes.find(be.items.getStackInSlot(SLOT_INPUT));

        if (hasBlades && recipe != null && be.energyStorage.getEnergyHE() >= HE_PER_TICK
                && be.canInsertOutput(recipe.createOutput())) {
            working = true;
            be.energyStorage.setEnergyHE(be.energyStorage.getEnergyHE() - HE_PER_TICK);
            be.progress++;
            dirty = true;

            if (be.progress >= MAX_PROGRESS) {
                be.progress = 0;
                be.items.extractItem(SLOT_INPUT, 1, false);
                be.insertOutput(recipe.createOutput());
                be.damageBlade(SLOT_BLADE_LEFT);
                be.damageBlade(SLOT_BLADE_RIGHT);
            }
        }

        if (!working && be.progress > 0) {
            be.progress = Math.max(0, be.progress - 2);
            dirty = true;
        }

        if (state.getValue(ShredderBlock.LIT) != working) {
            level.setBlock(pos, state.setValue(ShredderBlock.LIT, working), Block.UPDATE_ALL);
            dirty = true;
        }

        if (dirty) {
            be.setChanged();
        }
    }

    private void damageBlade(int slot) {
        ItemStack blade = items.getStackInSlot(slot);
        if (!blade.isEmpty() && blade.isDamageableItem()) {
            blade.setDamageValue(blade.getDamageValue() + 1);
            if (blade.getDamageValue() >= blade.getMaxDamage()) {
                items.setStackInSlot(slot, ItemStack.EMPTY);
            } else {
                items.setStackInSlot(slot, blade);
            }
        }
    }

    private boolean canInsertOutput(ItemStack result) {
        ItemStack out = items.getStackInSlot(SLOT_OUTPUT);
        if (out.isEmpty()) {
            return true;
        }
        if (!ItemStack.isSameItemSameComponents(out, result)) {
            return false;
        }
        return out.getCount() + result.getCount() <= out.getMaxStackSize();
    }

    private void insertOutput(ItemStack result) {
        ItemStack out = items.getStackInSlot(SLOT_OUTPUT);
        if (out.isEmpty()) {
            items.setStackInSlot(SLOT_OUTPUT, result.copy());
        } else {
            out.grow(result.getCount());
            items.setStackInSlot(SLOT_OUTPUT, out);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Items", items.serializeNBT(registries));
        energyStorage.saveAdditional(tag);
        tag.putInt("Progress", progress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Items")) {
            items.deserializeNBT(registries, tag.getCompound("Items"));
        }
        energyStorage.loadAdditional(tag);
        progress = tag.getInt("Progress");
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.hbm.shredder");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new ShredderMenu(containerId, playerInventory, this, data);
    }
}

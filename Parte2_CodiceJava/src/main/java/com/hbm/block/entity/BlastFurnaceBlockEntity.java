package com.hbm.block.entity;

import com.hbm.block.BlastFurnaceBlock;
import com.hbm.menu.BlastFurnaceMenu;
import com.hbm.recipe.BlastFurnaceRecipes;
import com.hbm.registry.ModBlockEntities;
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
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class BlastFurnaceBlockEntity extends BlockEntity implements MenuProvider {
    public static final int SLOT_INPUT_A = 0;
    public static final int SLOT_INPUT_B = 1;
    public static final int SLOT_FUEL = 2;
    public static final int SLOT_OUTPUT = 3;

    private final ItemStackHandler items = new ItemStackHandler(4) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private int burnTime;
    private int burnDuration;
    private int progress;
    private int maxProgress = 200;

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> burnTime;
                case 1 -> burnDuration;
                case 2 -> progress;
                case 3 -> maxProgress;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> burnTime = value;
                case 1 -> burnDuration = value;
                case 2 -> progress = value;
                case 3 -> maxProgress = value;
                default -> {}
            }
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public BlastFurnaceBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.BLAST_FURNACE_BE.get(), pos, blockState);
    }

    public ItemStackHandler getItems() {
        return items;
    }

    public ContainerData getData() {
        return data;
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

    public static void serverTick(Level level, BlockPos pos, BlockState state, BlastFurnaceBlockEntity be) {
        boolean wasLit = be.burnTime > 0;
        boolean dirty = false;

        if (be.burnTime > 0) {
            be.burnTime--;
        }

        BlastFurnaceRecipes.BlastRecipe recipe = BlastFurnaceRecipes.find(
                be.items.getStackInSlot(SLOT_INPUT_A),
                be.items.getStackInSlot(SLOT_INPUT_B)
        );
        boolean canProcess = recipe != null && be.canInsertOutput(recipe.createOutput());

        if (canProcess) {
            be.maxProgress = recipe.ticks();
            if (be.burnTime <= 0) {
                ItemStack fuel = be.items.getStackInSlot(SLOT_FUEL);
                int fuelTicks = fuel.getBurnTime(RecipeType.SMELTING);
                if (fuelTicks > 0) {
                    be.burnDuration = fuelTicks;
                    be.burnTime = fuelTicks;
                    if (fuel.hasCraftingRemainingItem()) {
                        be.items.setStackInSlot(SLOT_FUEL, fuel.getCraftingRemainingItem());
                    } else {
                        fuel.shrink(1);
                    }
                    dirty = true;
                }
            }

            if (be.burnTime > 0) {
                be.progress++;
                dirty = true;
                if (be.progress >= be.maxProgress) {
                    be.progress = 0;
                    be.items.extractItem(SLOT_INPUT_A, 1, false);
                    be.items.extractItem(SLOT_INPUT_B, 1, false);
                    be.insertOutput(recipe.createOutput());
                }
            } else if (be.progress > 0) {
                be.progress = Math.max(0, be.progress - 2);
                dirty = true;
            }
        } else if (be.progress > 0) {
            be.progress = 0;
            dirty = true;
        }

        boolean isLit = be.burnTime > 0;
        if (wasLit != isLit) {
            level.setBlock(pos, state.setValue(BlastFurnaceBlock.LIT, isLit), Block.UPDATE_ALL);
            dirty = true;
        }

        if (dirty) {
            be.setChanged();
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
        tag.putInt("BurnTime", burnTime);
        tag.putInt("BurnDuration", burnDuration);
        tag.putInt("Progress", progress);
        tag.putInt("MaxProgress", maxProgress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Items")) {
            items.deserializeNBT(registries, tag.getCompound("Items"));
        }
        burnTime = tag.getInt("BurnTime");
        burnDuration = tag.getInt("BurnDuration");
        progress = tag.getInt("Progress");
        maxProgress = Math.max(1, tag.getInt("MaxProgress"));
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.hbm.blast_furnace");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new BlastFurnaceMenu(containerId, playerInventory, this, data);
    }
}

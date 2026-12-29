package com.hbm.block.entity;

import com.hbm.api.energy.HbmEnergyStorage;
import com.hbm.block.ElectricFurnaceBlock;
import com.hbm.menu.ElectricFurnaceMenu;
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
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.annotation.Nullable;
import java.util.Optional;

public class ElectricFurnaceBlockEntity extends BlockEntity implements MenuProvider {
    public static final int SLOT_INPUT = 0;
    public static final int SLOT_OUTPUT = 1;
    public static final long CAPACITY = 50_000L;
    public static final long MAX_RECEIVE = 5_000L;
    public static final long HE_PER_TICK = 20L;
    public static final int MAX_PROGRESS = 100;

    private final ItemStackHandler items = new ItemStackHandler(2) {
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

    public ElectricFurnaceBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.ELECTRIC_FURNACE_BE.get(), pos, blockState);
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

    public static void serverTick(Level level, BlockPos pos, BlockState state, ElectricFurnaceBlockEntity be) {
        boolean working = false;
        boolean dirty = false;

        ItemStack input = be.items.getStackInSlot(SLOT_INPUT);
        if (!input.isEmpty() && be.energyStorage.getEnergyHE() >= HE_PER_TICK) {
            Optional<RecipeHolder<SmeltingRecipe>> recipeOpt = level.getRecipeManager()
                    .getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(input), level);
            if (recipeOpt.isPresent()) {
                ItemStack result = recipeOpt.get().value().getResultItem(level.registryAccess());
                if (!result.isEmpty() && be.canInsertOutput(result)) {
                    working = true;
                    be.energyStorage.setEnergyHE(be.energyStorage.getEnergyHE() - HE_PER_TICK);
                    be.progress++;
                    dirty = true;
                    if (be.progress >= MAX_PROGRESS) {
                        be.progress = 0;
                        be.items.extractItem(SLOT_INPUT, 1, false);
                        be.insertOutput(result);
                    }
                }
            }
        }

        if (!working && be.progress > 0) {
            be.progress = Math.max(0, be.progress - 2);
            dirty = true;
        }

        if (state.getValue(ElectricFurnaceBlock.LIT) != working) {
            level.setBlock(pos, state.setValue(ElectricFurnaceBlock.LIT, working), Block.UPDATE_ALL);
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
        return Component.translatable("block.hbm.electric_furnace");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new ElectricFurnaceMenu(containerId, playerInventory, this, data);
    }
}

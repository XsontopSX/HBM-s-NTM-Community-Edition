package com.hbm.block.entity;

import com.hbm.api.energy.HbmEnergyStorage;
import com.hbm.entity.BallisticMissileEntity;
import com.hbm.item.DesignatorItem;
import com.hbm.item.MissileItem;
import com.hbm.menu.LaunchPadMenu;
import com.hbm.registry.ModBlockEntities;
import com.hbm.registry.ModDataComponents;
import com.hbm.registry.ModEntities;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.annotation.Nullable;

public class LaunchPadBlockEntity extends BlockEntity implements MenuProvider {
    public static final int SLOT_MISSILE = 0;
    public static final int SLOT_DESIGNATOR = 1;
    public static final long CAPACITY = 100_000L;
    public static final long MAX_RECEIVE = 10_000L;
    public static final long LAUNCH_COST_HE = 50_000L;

    private final ItemStackHandler items = new ItemStackHandler(2) {
        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == SLOT_MISSILE
                    ? stack.getItem() instanceof MissileItem
                    : stack.getItem() instanceof DesignatorItem;
        }

        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private final HbmEnergyStorage energyStorage = new HbmEnergyStorage(CAPACITY, MAX_RECEIVE, 0L, this::setChanged);

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> (int) Math.min(Integer.MAX_VALUE, energyStorage.getEnergyHE());
                case 1 -> (int) Math.min(Integer.MAX_VALUE, energyStorage.getMaxEnergyHE());
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            if (index == 0) energyStorage.setEnergyHE(value);
        }

        @Override
        public int getCount() {
            return 2;
        }
    };

    public LaunchPadBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.LAUNCH_PAD_BE.get(), pos, blockState);
    }

    public ItemStackHandler getItems() { return items; }
    public HbmEnergyStorage getEnergyStorage() { return energyStorage; }
    public ContainerData getData() { return data; }

    public void dropContents() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(items.getSlots());
        for (int i = 0; i < items.getSlots(); i++) {
            container.setItem(i, items.getStackInSlot(i));
        }
        Containers.dropContents(level, worldPosition, container);
    }

    public void tryLaunch(ServerLevel serverLevel, @Nullable Player trigger) {
        ItemStack missileStack = items.getStackInSlot(SLOT_MISSILE);
        ItemStack designatorStack = items.getStackInSlot(SLOT_DESIGNATOR);

        if (!(missileStack.getItem() instanceof MissileItem missileItem)) {
            notify(trigger, "Launch aborted: no missile loaded!", ChatFormatting.RED);
            return;
        }
        BlockPos target = designatorStack.get(ModDataComponents.LINKED_POS.get());
        if (!(designatorStack.getItem() instanceof DesignatorItem) || target == null) {
            notify(trigger, "Launch aborted: no valid target designator!", ChatFormatting.RED);
            return;
        }
        if (energyStorage.getEnergyHE() < LAUNCH_COST_HE) {
            notify(trigger, String.format("Launch aborted: need %,d HE (have %,d HE)!", LAUNCH_COST_HE, energyStorage.getEnergyHE()), ChatFormatting.RED);
            return;
        }

        energyStorage.setEnergyHE(energyStorage.getEnergyHE() - LAUNCH_COST_HE);
        items.extractItem(SLOT_MISSILE, 1, false);

        BallisticMissileEntity missile = new BallisticMissileEntity(ModEntities.BALLISTIC_MISSILE.get(), serverLevel);
        missile.launch(worldPosition, target, missileItem.getMissileType());
        serverLevel.addFreshEntity(missile);
        serverLevel.playSound(null, worldPosition, SoundEvents.FIREWORK_ROCKET_LAUNCH, SoundSource.BLOCKS, 6.0f, 0.5f);
        notify(trigger, "MISSILE LAUNCHED -> [" + target.getX() + ", " + target.getY() + ", " + target.getZ() + "]", ChatFormatting.GOLD);
    }

    private static void notify(@Nullable Player player, String msg, ChatFormatting color) {
        if (player != null) {
            player.sendSystemMessage(Component.literal(msg).withStyle(color));
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Items", items.serializeNBT(registries));
        energyStorage.saveAdditional(tag);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Items")) {
            items.deserializeNBT(registries, tag.getCompound("Items"));
        }
        energyStorage.loadAdditional(tag);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.hbm.launch_pad");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new LaunchPadMenu(containerId, playerInventory, this, data);
    }
}

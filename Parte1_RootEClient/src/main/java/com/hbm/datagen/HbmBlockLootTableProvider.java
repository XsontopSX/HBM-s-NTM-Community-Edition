package com.hbm.datagen;

import com.hbm.registry.ModBlocks;
import com.hbm.registry.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class HbmBlockLootTableProvider extends BlockLootSubProvider {
    public HbmBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.ENERGY_BATTERY.get());
        dropSelf(ModBlocks.URANIUM_BLOCK.get());

        dropSelf(ModBlocks.ORE_URANIUM.get());
        dropSelf(ModBlocks.ORE_TITANIUM.get());
        dropSelf(ModBlocks.ORE_LEAD.get());
        dropSelf(ModBlocks.ORE_THORIUM.get());
        dropSelf(ModBlocks.ORE_TUNGSTEN.get());
        dropSelf(ModBlocks.ORE_NITER.get());
        add(ModBlocks.ORE_SULFUR.get(), block -> createOreDrop(block, ModItems.SULFUR.get()));
        add(ModBlocks.ORE_FLUORITE.get(), block -> createOreDrop(block, ModItems.FLUORITE.get()));

        dropSelf(ModBlocks.STEEL_BLOCK.get());
        dropSelf(ModBlocks.TITANIUM_BLOCK.get());
        dropSelf(ModBlocks.LEAD_BLOCK.get());
        dropSelf(ModBlocks.RED_COPPER_BLOCK.get());

        dropSelf(ModBlocks.RED_CABLE.get());
        dropSelf(ModBlocks.FLUID_DUCT.get());

        dropSelf(ModBlocks.BLAST_FURNACE.get());
        dropSelf(ModBlocks.COAL_GENERATOR.get());
        dropSelf(ModBlocks.ELECTRIC_FURNACE.get());
        dropSelf(ModBlocks.SHREDDER.get());

        // Phase 3
        dropSelf(ModBlocks.RBMK_FUEL_ROD.get());
        dropSelf(ModBlocks.RBMK_CONTROL_ROD.get());
        dropSelf(ModBlocks.RBMK_BOILER.get());
        dropSelf(ModBlocks.RBMK_MODERATOR.get());
        dropSelf(ModBlocks.RBMK_REFLECTOR.get());
        dropSelf(ModBlocks.RBMK_BLANK.get());
        dropSelf(ModBlocks.STEAM_TURBINE.get());

        // Phase 4
        dropSelf(ModBlocks.WASTE_TRINITITE.get());
        dropSelf(ModBlocks.WASTE_GRASS.get());
        dropSelf(ModBlocks.WASTE_BLOCK.get());
        dropSelf(ModBlocks.NUKE_CHARGE.get());
        dropSelf(ModBlocks.NUKE_N2.get());
        dropSelf(ModBlocks.NUKE_FATMAN.get());
        dropSelf(ModBlocks.NUKE_TSAR.get());
        dropSelf(ModBlocks.LAUNCH_PAD.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream()
                .map(Holder::value)
                .filter(b -> b != ModBlocks.DUMMY_BLOCK.get())
                .toList();
    }
}

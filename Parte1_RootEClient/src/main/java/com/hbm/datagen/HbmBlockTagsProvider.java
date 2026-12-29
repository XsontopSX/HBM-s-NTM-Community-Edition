package com.hbm.datagen;

import com.hbm.HbmMod;
import com.hbm.registry.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class HbmBlockTagsProvider extends BlockTagsProvider {
    public HbmBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                                @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, HbmMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.ENERGY_BATTERY.get())
                .add(ModBlocks.URANIUM_BLOCK.get())
                .add(ModBlocks.ORE_URANIUM.get())
                .add(ModBlocks.ORE_TITANIUM.get())
                .add(ModBlocks.ORE_LEAD.get())
                .add(ModBlocks.ORE_THORIUM.get())
                .add(ModBlocks.ORE_TUNGSTEN.get())
                .add(ModBlocks.ORE_SULFUR.get())
                .add(ModBlocks.ORE_NITER.get())
                .add(ModBlocks.ORE_FLUORITE.get())
                .add(ModBlocks.STEEL_BLOCK.get())
                .add(ModBlocks.TITANIUM_BLOCK.get())
                .add(ModBlocks.LEAD_BLOCK.get())
                .add(ModBlocks.RED_COPPER_BLOCK.get())
                .add(ModBlocks.RED_CABLE.get())
                .add(ModBlocks.FLUID_DUCT.get())
                .add(ModBlocks.BLAST_FURNACE.get())
                .add(ModBlocks.COAL_GENERATOR.get())
                .add(ModBlocks.ELECTRIC_FURNACE.get())
                .add(ModBlocks.SHREDDER.get())
                .add(ModBlocks.RBMK_FUEL_ROD.get())
                .add(ModBlocks.RBMK_CONTROL_ROD.get())
                .add(ModBlocks.RBMK_BOILER.get())
                .add(ModBlocks.RBMK_MODERATOR.get())
                .add(ModBlocks.RBMK_REFLECTOR.get())
                .add(ModBlocks.RBMK_BLANK.get())
                .add(ModBlocks.STEAM_TURBINE.get())
                .add(ModBlocks.WASTE_TRINITITE.get())
                .add(ModBlocks.WASTE_BLOCK.get())
                .add(ModBlocks.NUKE_CHARGE.get())
                .add(ModBlocks.NUKE_N2.get())
                .add(ModBlocks.NUKE_FATMAN.get())
                .add(ModBlocks.NUKE_TSAR.get())
                .add(ModBlocks.LAUNCH_PAD.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.ORE_LEAD.get())
                .add(ModBlocks.ORE_SULFUR.get())
                .add(ModBlocks.ORE_NITER.get())
                .add(ModBlocks.ORE_FLUORITE.get())
                .add(ModBlocks.RED_CABLE.get())
                .add(ModBlocks.FLUID_DUCT.get())
                .add(ModBlocks.BLAST_FURNACE.get())
                .add(ModBlocks.COAL_GENERATOR.get())
                .add(ModBlocks.ELECTRIC_FURNACE.get())
                .add(ModBlocks.SHREDDER.get())
                .add(ModBlocks.ENERGY_BATTERY.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.ORE_URANIUM.get())
                .add(ModBlocks.ORE_TITANIUM.get())
                .add(ModBlocks.ORE_THORIUM.get())
                .add(ModBlocks.ORE_TUNGSTEN.get())
                .add(ModBlocks.URANIUM_BLOCK.get())
                .add(ModBlocks.STEEL_BLOCK.get())
                .add(ModBlocks.TITANIUM_BLOCK.get())
                .add(ModBlocks.LEAD_BLOCK.get())
                .add(ModBlocks.RED_COPPER_BLOCK.get())
                .add(ModBlocks.RBMK_FUEL_ROD.get())
                .add(ModBlocks.RBMK_CONTROL_ROD.get())
                .add(ModBlocks.RBMK_BOILER.get())
                .add(ModBlocks.RBMK_MODERATOR.get())
                .add(ModBlocks.RBMK_REFLECTOR.get())
                .add(ModBlocks.RBMK_BLANK.get())
                .add(ModBlocks.STEAM_TURBINE.get())
                .add(ModBlocks.WASTE_BLOCK.get())
                .add(ModBlocks.LAUNCH_PAD.get());
    }
}

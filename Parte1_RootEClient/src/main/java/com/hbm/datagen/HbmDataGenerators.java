package com.hbm.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public final class HbmDataGenerators {
    private HbmDataGenerators() {
    }

    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        // Client
        generator.addProvider(event.includeClient(), new HbmBlockStateProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new HbmItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new HbmLanguageProvider(packOutput));

        // Server
        generator.addProvider(event.includeServer(), new LootTableProvider(
                packOutput,
                Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(HbmBlockLootTableProvider::new, LootContextParamSets.BLOCK)),
                lookupProvider
        ));
        generator.addProvider(event.includeServer(), new HbmBlockTagsProvider(packOutput, lookupProvider, existingFileHelper));
        generator.addProvider(event.includeServer(), new HbmRecipeProvider(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new HbmWorldGenProvider(packOutput, lookupProvider));
    }
}

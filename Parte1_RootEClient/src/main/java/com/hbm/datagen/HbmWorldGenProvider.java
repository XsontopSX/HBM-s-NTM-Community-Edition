package com.hbm.datagen;

import com.hbm.HbmMod;
import com.hbm.registry.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class HbmWorldGenProvider extends DatapackBuiltinEntriesProvider {
    public static final ResourceKey<ConfiguredFeature<?, ?>> URANIUM_ORE_CFG = cfKey("ore_uranium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TITANIUM_ORE_CFG = cfKey("ore_titanium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAD_ORE_CFG = cfKey("ore_lead");
    public static final ResourceKey<ConfiguredFeature<?, ?>> THORIUM_ORE_CFG = cfKey("ore_thorium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TUNGSTEN_ORE_CFG = cfKey("ore_tungsten");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SULFUR_ORE_CFG = cfKey("ore_sulfur");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NITER_ORE_CFG = cfKey("ore_niter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLUORITE_ORE_CFG = cfKey("ore_fluorite");

    public static final ResourceKey<PlacedFeature> URANIUM_ORE_PLACED = pfKey("ore_uranium");
    public static final ResourceKey<PlacedFeature> TITANIUM_ORE_PLACED = pfKey("ore_titanium");
    public static final ResourceKey<PlacedFeature> LEAD_ORE_PLACED = pfKey("ore_lead");
    public static final ResourceKey<PlacedFeature> THORIUM_ORE_PLACED = pfKey("ore_thorium");
    public static final ResourceKey<PlacedFeature> TUNGSTEN_ORE_PLACED = pfKey("ore_tungsten");
    public static final ResourceKey<PlacedFeature> SULFUR_ORE_PLACED = pfKey("ore_sulfur");
    public static final ResourceKey<PlacedFeature> NITER_ORE_PLACED = pfKey("ore_niter");
    public static final ResourceKey<PlacedFeature> FLUORITE_ORE_PLACED = pfKey("ore_fluorite");

    public static final ResourceKey<BiomeModifier> ADD_ORES_MODIFIER =
            ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(HbmMod.MOD_ID, "add_hbm_ores"));

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, HbmWorldGenProvider::bootstrapConfigured)
            .add(Registries.PLACED_FEATURE, HbmWorldGenProvider::bootstrapPlaced)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, HbmWorldGenProvider::bootstrapBiomeModifiers);

    public HbmWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(HbmMod.MOD_ID));
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> cfKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(HbmMod.MOD_ID, name));
    }

    private static ResourceKey<PlacedFeature> pfKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(HbmMod.MOD_ID, name));
    }

    private static void bootstrapConfigured(BootstrapContext<ConfiguredFeature<?, ?>> ctx) {
        RuleTest stone = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslate = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        registerOre(ctx, URANIUM_ORE_CFG, ModBlocks.ORE_URANIUM.get(), stone, deepslate, 6);
        registerOre(ctx, TITANIUM_ORE_CFG, ModBlocks.ORE_TITANIUM.get(), stone, deepslate, 7);
        registerOre(ctx, LEAD_ORE_CFG, ModBlocks.ORE_LEAD.get(), stone, deepslate, 8);
        registerOre(ctx, THORIUM_ORE_CFG, ModBlocks.ORE_THORIUM.get(), stone, deepslate, 5);
        registerOre(ctx, TUNGSTEN_ORE_CFG, ModBlocks.ORE_TUNGSTEN.get(), stone, deepslate, 5);
        registerOre(ctx, SULFUR_ORE_CFG, ModBlocks.ORE_SULFUR.get(), stone, deepslate, 9);
        registerOre(ctx, NITER_ORE_CFG, ModBlocks.ORE_NITER.get(), stone, deepslate, 8);
        registerOre(ctx, FLUORITE_ORE_CFG, ModBlocks.ORE_FLUORITE.get(), stone, deepslate, 8);
    }

    private static void registerOre(BootstrapContext<ConfiguredFeature<?, ?>> ctx,
                                    ResourceKey<ConfiguredFeature<?, ?>> key,
                                    Block ore, RuleTest stone, RuleTest deepslate, int veinSize) {
        List<OreConfiguration.TargetBlockState> targets = List.of(
                OreConfiguration.target(stone, ore.defaultBlockState()),
                OreConfiguration.target(deepslate, ore.defaultBlockState())
        );
        ctx.register(key, new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(targets, veinSize)));
    }

    private static void bootstrapPlaced(BootstrapContext<PlacedFeature> ctx) {
        var configured = ctx.lookup(Registries.CONFIGURED_FEATURE);
        registerPlaced(ctx, configured, URANIUM_ORE_PLACED, URANIUM_ORE_CFG, 8, -48, 32);
        registerPlaced(ctx, configured, TITANIUM_ORE_PLACED, TITANIUM_ORE_CFG, 9, -32, 48);
        registerPlaced(ctx, configured, LEAD_ORE_PLACED, LEAD_ORE_CFG, 10, -32, 56);
        registerPlaced(ctx, configured, THORIUM_ORE_PLACED, THORIUM_ORE_CFG, 6, -64, 16);
        registerPlaced(ctx, configured, TUNGSTEN_ORE_PLACED, TUNGSTEN_ORE_CFG, 6, -64, 24);
        registerPlaced(ctx, configured, SULFUR_ORE_PLACED, SULFUR_ORE_CFG, 10, 0, 64);
        registerPlaced(ctx, configured, NITER_ORE_PLACED, NITER_ORE_CFG, 9, 0, 64);
        registerPlaced(ctx, configured, FLUORITE_ORE_PLACED, FLUORITE_ORE_CFG, 9, -16, 48);
    }

    private static void registerPlaced(BootstrapContext<PlacedFeature> ctx,
                                       net.minecraft.core.HolderGetter<ConfiguredFeature<?, ?>> configured,
                                       ResourceKey<PlacedFeature> placedKey,
                                       ResourceKey<ConfiguredFeature<?, ?>> cfgKey,
                                       int veinsPerChunk, int minY, int maxY) {
        List<PlacementModifier> modifiers = List.of(
                CountPlacement.of(veinsPerChunk),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.absolute(minY), VerticalAnchor.absolute(maxY)),
                BiomeFilter.biome()
        );
        ctx.register(placedKey, new PlacedFeature(configured.getOrThrow(cfgKey), modifiers));
    }

    private static void bootstrapBiomeModifiers(BootstrapContext<BiomeModifier> ctx) {
        var placed = ctx.lookup(Registries.PLACED_FEATURE);
        var biomes = ctx.lookup(Registries.BIOME);
        ctx.register(ADD_ORES_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(
                        placed.getOrThrow(URANIUM_ORE_PLACED),
                        placed.getOrThrow(TITANIUM_ORE_PLACED),
                        placed.getOrThrow(LEAD_ORE_PLACED),
                        placed.getOrThrow(THORIUM_ORE_PLACED),
                        placed.getOrThrow(TUNGSTEN_ORE_PLACED),
                        placed.getOrThrow(SULFUR_ORE_PLACED),
                        placed.getOrThrow(NITER_ORE_PLACED),
                        placed.getOrThrow(FLUORITE_ORE_PLACED)
                ),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
    }
}

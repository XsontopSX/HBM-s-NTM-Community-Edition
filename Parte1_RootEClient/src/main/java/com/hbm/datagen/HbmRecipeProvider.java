package com.hbm.datagen;

import com.hbm.HbmMod;
import com.hbm.registry.ModBlocks;
import com.hbm.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class HbmRecipeProvider extends RecipeProvider {
    public HbmRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput out) {
        // Smelting & Blasting - Ores -> Ingots
        smeltAndBlast(out, ModBlocks.ORE_URANIUM.get(), ModItems.URANIUM_INGOT.get(), 1.0f, "uranium_from_ore");
        smeltAndBlast(out, ModBlocks.ORE_TITANIUM.get(), ModItems.TITANIUM_INGOT.get(), 0.9f, "titanium_from_ore");
        smeltAndBlast(out, ModBlocks.ORE_LEAD.get(), ModItems.LEAD_INGOT.get(), 0.7f, "lead_from_ore");
        smeltAndBlast(out, ModBlocks.ORE_THORIUM.get(), ModItems.THORIUM_INGOT.get(), 1.0f, "thorium_from_ore");
        smeltAndBlast(out, ModBlocks.ORE_TUNGSTEN.get(), ModItems.TUNGSTEN_INGOT.get(), 1.2f, "tungsten_from_ore");

        // Smelting & Blasting - Powders -> Ingots
        smeltAndBlast(out, ModItems.IRON_POWDER.get(), Items.IRON_INGOT, 0.7f, "iron_from_powder");
        smeltAndBlast(out, ModItems.GOLD_POWDER.get(), Items.GOLD_INGOT, 1.0f, "gold_from_powder");
        smeltAndBlast(out, ModItems.COPPER_POWDER.get(), Items.COPPER_INGOT, 0.7f, "copper_from_powder");
        smeltAndBlast(out, ModItems.URANIUM_POWDER.get(), ModItems.URANIUM_INGOT.get(), 1.0f, "uranium_from_powder");
        smeltAndBlast(out, ModItems.TITANIUM_POWDER.get(), ModItems.TITANIUM_INGOT.get(), 0.9f, "titanium_from_powder");
        smeltAndBlast(out, ModItems.LEAD_POWDER.get(), ModItems.LEAD_INGOT.get(), 0.7f, "lead_from_powder");

        // Storage blocks 9 <-> 1
        storageBlock(out, ModItems.URANIUM_INGOT.get(), ModBlocks.URANIUM_BLOCK.get(), "uranium");
        storageBlock(out, ModItems.STEEL_INGOT.get(), ModBlocks.STEEL_BLOCK.get(), "steel");
        storageBlock(out, ModItems.TITANIUM_INGOT.get(), ModBlocks.TITANIUM_BLOCK.get(), "titanium");
        storageBlock(out, ModItems.LEAD_INGOT.get(), ModBlocks.LEAD_BLOCK.get(), "lead");
        storageBlock(out, ModItems.RED_COPPER_INGOT.get(), ModBlocks.RED_COPPER_BLOCK.get(), "red_copper");

        // Plates & Components
        plateRecipe(out, Items.IRON_INGOT, ModItems.IRON_PLATE.get(), "iron_plate");
        plateRecipe(out, ModItems.STEEL_INGOT.get(), ModItems.STEEL_PLATE.get(), "steel_plate");
        plateRecipe(out, ModItems.LEAD_INGOT.get(), ModItems.LEAD_PLATE.get(), "lead_plate");
        plateRecipe(out, ModItems.TITANIUM_INGOT.get(), ModItems.TITANIUM_PLATE.get(), "titanium_plate");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.RED_COPPER_WIRE.get(), 4)
                .pattern("RR")
                .define('R', ModItems.RED_COPPER_INGOT.get())
                .unlockedBy("has_red_copper", has(ModItems.RED_COPPER_INGOT.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.COPPER_COIL.get())
                .pattern("WWW")
                .pattern("WIW")
                .pattern("WWW")
                .define('W', ModItems.RED_COPPER_WIRE.get())
                .define('I', Items.IRON_INGOT)
                .unlockedBy("has_wire", has(ModItems.RED_COPPER_WIRE.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TITANIUM_BLADE.get())
                .pattern(" T ")
                .pattern("TCT")
                .pattern(" T ")
                .define('T', ModItems.TITANIUM_INGOT.get())
                .define('C', ModItems.STEEL_INGOT.get())
                .unlockedBy("has_titanium", has(ModItems.TITANIUM_INGOT.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TUNGSTEN_BLADE.get())
                .pattern(" T ")
                .pattern("TCT")
                .pattern(" T ")
                .define('T', ModItems.TUNGSTEN_INGOT.get())
                .define('C', ModItems.STEEL_INGOT.get())
                .unlockedBy("has_tungsten", has(ModItems.TUNGSTEN_INGOT.get()))
                .save(out);

        // Tools
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.GUIDE_BOOK.get())
                .requires(Items.BOOK)
                .requires(Items.IRON_INGOT)
                .unlockedBy("has_book", has(Items.BOOK))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.GEIGER_COUNTER.get())
                .pattern(" I ")
                .pattern("LRL")
                .pattern("IGI")
                .define('I', ModItems.IRON_PLATE.get())
                .define('L', ModItems.LEAD_INGOT.get())
                .define('R', Items.REDSTONE)
                .define('G', Items.GLASS_PANE)
                .unlockedBy("has_lead", has(ModItems.LEAD_INGOT.get()))
                .save(out);

        // Transport
        ShapedRecipeBuilder.shaped(RecipeCategory.TRANSPORTATION, ModBlocks.RED_CABLE.get(), 8)
                .pattern("RCR")
                .define('R', ModItems.RED_COPPER_INGOT.get())
                .define('C', ModItems.RED_COPPER_WIRE.get())
                .unlockedBy("has_red_copper", has(ModItems.RED_COPPER_INGOT.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.TRANSPORTATION, ModBlocks.FLUID_DUCT.get(), 8)
                .pattern("PIP")
                .define('P', ModItems.IRON_PLATE.get())
                .define('I', Items.IRON_INGOT)
                .unlockedBy("has_iron_plate", has(ModItems.IRON_PLATE.get()))
                .save(out);

        // Machines & Battery
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.BLAST_FURNACE.get())
                .pattern("BBB")
                .pattern("BFB")
                .pattern("SSS")
                .define('B', Items.BRICKS)
                .define('F', Items.FURNACE)
                .define('S', Items.IRON_INGOT)
                .unlockedBy("has_furnace", has(Items.FURNACE))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.COAL_GENERATOR.get())
                .pattern("IPI")
                .pattern("CFC")
                .pattern("IPI")
                .define('I', ModItems.IRON_PLATE.get())
                .define('P', ModItems.STEEL_PLATE.get())
                .define('C', ModItems.COPPER_COIL.get())
                .define('F', Items.FURNACE)
                .unlockedBy("has_coil", has(ModItems.COPPER_COIL.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.ELECTRIC_FURNACE.get())
                .pattern("SPS")
                .pattern("CFC")
                .pattern("SWS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('P', ModItems.IRON_PLATE.get())
                .define('C', ModItems.COPPER_COIL.get())
                .define('F', Items.FURNACE)
                .define('W', ModItems.RED_COPPER_WIRE.get())
                .unlockedBy("has_coil", has(ModItems.COPPER_COIL.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.SHREDDER.get())
                .pattern("SPS")
                .pattern("BGB")
                .pattern("SCS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('P', ModItems.TITANIUM_PLATE.get())
                .define('B', ModItems.TITANIUM_BLADE.get())
                .define('G', Items.PISTON)
                .define('C', ModItems.COPPER_COIL.get())
                .unlockedBy("has_blade", has(ModItems.TITANIUM_BLADE.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.ENERGY_BATTERY.get())
                .pattern("SRS")
                .pattern("LSL")
                .pattern("SRS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('L', ModItems.LEAD_PLATE.get())
                .define('R', ModItems.RED_COPPER_INGOT.get())
                .unlockedBy("has_steel", has(ModItems.STEEL_INGOT.get()))
                .save(out);

        // Phase 3: RBMK Columns & Steam Turbine
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RBMK_BLANK.get())
                .pattern("SLS")
                .pattern("L L")
                .pattern("SLS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('L', ModItems.LEAD_PLATE.get())
                .unlockedBy("has_steel_plate", has(ModItems.STEEL_PLATE.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RBMK_FUEL_ROD.get())
                .pattern("SFS")
                .pattern("LRL")
                .pattern("STS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('F', ModItems.FLUORITE.get())
                .define('L', ModItems.LEAD_PLATE.get())
                .define('R', ModBlocks.RBMK_BLANK.get())
                .define('T', ModItems.TITANIUM_PLATE.get())
                .unlockedBy("has_rbmk_blank", has(ModBlocks.RBMK_BLANK.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RBMK_CONTROL_ROD.get())
                .pattern("SPS")
                .pattern("LRL")
                .pattern("SGS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('P', Items.PISTON)
                .define('L', ModItems.LEAD_PLATE.get())
                .define('R', ModBlocks.RBMK_BLANK.get())
                .define('G', Items.REDSTONE)
                .unlockedBy("has_rbmk_blank", has(ModBlocks.RBMK_BLANK.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RBMK_BOILER.get())
                .pattern("SDS")
                .pattern("DRD")
                .pattern("SDS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('D', ModBlocks.FLUID_DUCT.get())
                .define('R', ModBlocks.RBMK_BLANK.get())
                .unlockedBy("has_rbmk_blank", has(ModBlocks.RBMK_BLANK.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RBMK_MODERATOR.get())
                .pattern("SCS")
                .pattern("CRC")
                .pattern("SCS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('C', Items.COAL_BLOCK)
                .define('R', ModBlocks.RBMK_BLANK.get())
                .unlockedBy("has_rbmk_blank", has(ModBlocks.RBMK_BLANK.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RBMK_REFLECTOR.get())
                .pattern("STS")
                .pattern("TRT")
                .pattern("STS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('T', ModItems.TUNGSTEN_INGOT.get())
                .define('R', ModBlocks.RBMK_BLANK.get())
                .unlockedBy("has_rbmk_blank", has(ModBlocks.RBMK_BLANK.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.STEAM_TURBINE.get())
                .pattern("SDS")
                .pattern("BTB")
                .pattern("SCS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('D', ModBlocks.FLUID_DUCT.get())
                .define('B', ModItems.TITANIUM_BLADE.get())
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('C', ModItems.COPPER_COIL.get())
                .unlockedBy("has_titanium_blade", has(ModItems.TITANIUM_BLADE.get()))
                .save(out);

        // RBMK Fuel Rods
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.RBMK_FUEL_UEU.get())
                .pattern("T")
                .pattern("U")
                .pattern("T")
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('U', ModItems.URANIUM_INGOT.get())
                .unlockedBy("has_uranium", has(ModItems.URANIUM_INGOT.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.RBMK_FUEL_MEU.get())
                .pattern(" U ")
                .pattern("TPT")
                .pattern(" U ")
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('U', ModItems.URANIUM_INGOT.get())
                .define('P', ModItems.URANIUM_POWDER.get())
                .unlockedBy("has_uranium", has(ModItems.URANIUM_INGOT.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.RBMK_FUEL_HEU235.get())
                .pattern("TUT")
                .pattern("UFU")
                .pattern("TUT")
                .define('T', ModItems.TUNGSTEN_INGOT.get())
                .define('U', ModItems.URANIUM_INGOT.get())
                .define('F', ModItems.FLUORITE.get())
                .unlockedBy("has_uranium", has(ModItems.URANIUM_INGOT.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.RBMK_FUEL_MOX.get())
                .pattern("TPT")
                .pattern("PUP")
                .pattern("TPT")
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('P', ModItems.PLUTONIUM_INGOT.get())
                .define('U', ModItems.URANIUM_INGOT.get())
                .unlockedBy("has_plutonium", has(ModItems.PLUTONIUM_INGOT.get()))
                .save(out);

        // Hazmat Cloth & Suit
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.HAZMAT_CLOTH.get(), 4)
                .pattern("WL")
                .pattern("LW")
                .define('W', Items.YELLOW_WOOL)
                .define('L', ModItems.LEAD_PLATE.get())
                .unlockedBy("has_lead_plate", has(ModItems.LEAD_PLATE.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.HAZMAT_HELMET.get())
                .pattern("CCC")
                .pattern("CGC")
                .define('C', ModItems.HAZMAT_CLOTH.get())
                .define('G', Items.GLASS_PANE)
                .unlockedBy("has_hazmat_cloth", has(ModItems.HAZMAT_CLOTH.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.HAZMAT_CHESTPLATE.get())
                .pattern("C C")
                .pattern("CCC")
                .pattern("CCC")
                .define('C', ModItems.HAZMAT_CLOTH.get())
                .unlockedBy("has_hazmat_cloth", has(ModItems.HAZMAT_CLOTH.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.HAZMAT_LEGGINGS.get())
                .pattern("CCC")
                .pattern("C C")
                .pattern("C C")
                .define('C', ModItems.HAZMAT_CLOTH.get())
                .unlockedBy("has_hazmat_cloth", has(ModItems.HAZMAT_CLOTH.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.HAZMAT_BOOTS.get())
                .pattern("C C")
                .pattern("C C")
                .define('C', ModItems.HAZMAT_CLOTH.get())
                .unlockedBy("has_hazmat_cloth", has(ModItems.HAZMAT_CLOTH.get()))
                .save(out);

        // Medical
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.RADAWAY.get())
                .pattern(" S ")
                .pattern("FBF")
                .pattern(" I ")
                .define('S', ModItems.SULFUR.get())
                .define('F', ModItems.FLUORITE.get())
                .define('B', Items.GLASS_BOTTLE)
                .define('I', Items.IRON_INGOT)
                .unlockedBy("has_fluorite", has(ModItems.FLUORITE.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.RADAWAY_STRONG.get())
                .pattern("RPR")
                .pattern("RDR")
                .pattern("RRR")
                .define('R', ModItems.RADAWAY.get())
                .define('P', Items.PRISMARINE_CRYSTALS)
                .define('D', Items.DIAMOND)
                .unlockedBy("has_radaway", has(ModItems.RADAWAY.get()))
                .save(out);

        // Phase 4 & 5: Waste Storage, Bombs, Missiles, Launch Pad & PAA Armor
        storageBlock(out, ModItems.NUCLEAR_WASTE.get(), ModBlocks.WASTE_BLOCK.get(), "waste");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.DETONATOR.get())
                .pattern(" R ")
                .pattern("ILI")
                .pattern(" S ")
                .define('R', Items.REDSTONE_TORCH)
                .define('I', ModItems.IRON_PLATE.get())
                .define('L', ModItems.RED_COPPER_WIRE.get())
                .define('S', ModItems.STEEL_PLATE.get())
                .unlockedBy("has_steel_plate", has(ModItems.STEEL_PLATE.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.DESIGNATOR.get())
                .pattern(" G ")
                .pattern("IRI")
                .pattern(" S ")
                .define('G', Items.GLASS_PANE)
                .define('I', ModItems.STEEL_PLATE.get())
                .define('R', Items.COMPASS)
                .define('S', ModItems.RED_COPPER_WIRE.get())
                .unlockedBy("has_compass", has(Items.COMPASS))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModBlocks.NUKE_CHARGE.get())
                .pattern("STS")
                .pattern("TUT")
                .pattern("STS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('T', Items.TNT)
                .define('U', ModItems.URANIUM_INGOT.get())
                .unlockedBy("has_uranium", has(ModItems.URANIUM_INGOT.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModBlocks.NUKE_N2.get())
                .pattern("STS")
                .pattern("TFT")
                .pattern("STS")
                .define('S', ModItems.TITANIUM_PLATE.get())
                .define('T', Items.TNT)
                .define('F', ModItems.SULFUR.get())
                .unlockedBy("has_sulfur", has(ModItems.SULFUR.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModBlocks.NUKE_FATMAN.get())
                .pattern("SPS")
                .pattern("TPT")
                .pattern("SCS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('P', ModItems.PLUTONIUM_INGOT.get())
                .define('T', Items.TNT)
                .define('C', ModBlocks.NUKE_CHARGE.get())
                .unlockedBy("has_plutonium", has(ModItems.PLUTONIUM_INGOT.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModBlocks.NUKE_TSAR.get())
                .pattern("TWT")
                .pattern("FNF")
                .pattern("TWT")
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('W', ModItems.TUNGSTEN_INGOT.get())
                .define('F', ModBlocks.NUKE_FATMAN.get())
                .define('N', ModItems.RBMK_FUEL_HEU235.get())
                .unlockedBy("has_fatman", has(ModBlocks.NUKE_FATMAN.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.LAUNCH_PAD.get())
                .pattern("SWS")
                .pattern("CGC")
                .pattern("SSS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('W', ModItems.TITANIUM_PLATE.get())
                .define('C', ModItems.COPPER_COIL.get())
                .define('G', Items.REDSTONE_BLOCK)
                .unlockedBy("has_steel_plate", has(ModItems.STEEL_PLATE.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.MISSILE_GENERIC.get())
                .pattern(" S ")
                .pattern("STS")
                .pattern("SFS")
                .define('S', ModItems.STEEL_PLATE.get())
                .define('T', Items.TNT)
                .define('F', ModItems.SULFUR.get())
                .unlockedBy("has_steel_plate", has(ModItems.STEEL_PLATE.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.MISSILE_INCENDIARY.get())
                .pattern(" B ")
                .pattern("SMS")
                .pattern("SFS")
                .define('B', Items.BLAZE_POWDER)
                .define('M', ModItems.MISSILE_GENERIC.get())
                .define('S', ModItems.SULFUR.get())
                .define('F', Items.FIRE_CHARGE)
                .unlockedBy("has_missile", has(ModItems.MISSILE_GENERIC.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.MISSILE_NUCLEAR.get())
                .pattern(" T ")
                .pattern("SMS")
                .pattern("TCT")
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('M', ModItems.MISSILE_GENERIC.get())
                .define('S', ModItems.LEAD_PLATE.get())
                .define('C', ModBlocks.NUKE_CHARGE.get())
                .unlockedBy("has_nuke_charge", has(ModBlocks.NUKE_CHARGE.get()))
                .save(out);

        // PAA Endgame Hazmat Suit
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.HAZMAT_PAA_HELMET.get())
                .pattern("TTT")
                .pattern("LHL")
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('L', ModItems.LEAD_PLATE.get())
                .define('H', ModItems.HAZMAT_HELMET.get())
                .unlockedBy("has_hazmat", has(ModItems.HAZMAT_HELMET.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.HAZMAT_PAA_CHESTPLATE.get())
                .pattern("T T")
                .pattern("LCL")
                .pattern("TWT")
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('L', ModItems.LEAD_PLATE.get())
                .define('C', ModItems.HAZMAT_CHESTPLATE.get())
                .define('W', ModItems.TUNGSTEN_INGOT.get())
                .unlockedBy("has_hazmat", has(ModItems.HAZMAT_CHESTPLATE.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.HAZMAT_PAA_LEGGINGS.get())
                .pattern("TTT")
                .pattern("LHL")
                .pattern("T T")
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('L', ModItems.LEAD_PLATE.get())
                .define('H', ModItems.HAZMAT_LEGGINGS.get())
                .unlockedBy("has_hazmat", has(ModItems.HAZMAT_LEGGINGS.get()))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.HAZMAT_PAA_BOOTS.get())
                .pattern("LHL")
                .pattern("T T")
                .define('T', ModItems.TITANIUM_PLATE.get())
                .define('L', ModItems.LEAD_PLATE.get())
                .define('H', ModItems.HAZMAT_BOOTS.get())
                .unlockedBy("has_hazmat", has(ModItems.HAZMAT_BOOTS.get()))
                .save(out);
    }

    private void smeltAndBlast(RecipeOutput out, ItemLike input, ItemLike output, float xp, String name) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), RecipeCategory.MISC, output, xp, 200)
                .unlockedBy("has_input", has(input))
                .save(out, HbmMod.MOD_ID + ":smelting/" + name);
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(input), RecipeCategory.MISC, output, xp, 100)
                .unlockedBy("has_input", has(input))
                .save(out, HbmMod.MOD_ID + ":blasting/" + name);
    }

    private void storageBlock(RecipeOutput out, Item ingot, ItemLike block, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, block)
                .pattern("III")
                .pattern("III")
                .pattern("III")
                .define('I', ingot)
                .unlockedBy("has_" + name, has(ingot))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ingot, 9)
                .requires(block)
                .unlockedBy("has_" + name + "_block", has(block))
                .save(out, HbmMod.MOD_ID + ":" + name + "_ingot_from_block");
    }

    private void plateRecipe(RecipeOutput out, Item ingot, Item plate, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, plate, 2)
                .pattern("II")
                .pattern("II")
                .define('I', ingot)
                .unlockedBy("has_" + name, has(ingot))
                .save(out);
    }
}

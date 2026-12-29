package com.hbm.registry;

import com.hbm.HbmMod;
import com.hbm.item.DesignatorItem;
import com.hbm.item.DetonatorItem;
import com.hbm.item.GeigerCounterItem;
import com.hbm.item.GuideBookItem;
import com.hbm.item.MissileItem;
import com.hbm.item.RadAwayItem;
import com.hbm.item.RbmkFuelItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HbmMod.MOD_ID);

    // BlockItems - Core
    public static final DeferredItem<BlockItem> ENERGY_BATTERY_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ENERGY_BATTERY);
    public static final DeferredItem<BlockItem> URANIUM_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.URANIUM_BLOCK);

    // BlockItems - Ores
    public static final DeferredItem<BlockItem> ORE_URANIUM_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ORE_URANIUM);
    public static final DeferredItem<BlockItem> ORE_TITANIUM_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ORE_TITANIUM);
    public static final DeferredItem<BlockItem> ORE_LEAD_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ORE_LEAD);
    public static final DeferredItem<BlockItem> ORE_THORIUM_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ORE_THORIUM);
    public static final DeferredItem<BlockItem> ORE_TUNGSTEN_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ORE_TUNGSTEN);
    public static final DeferredItem<BlockItem> ORE_SULFUR_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ORE_SULFUR);
    public static final DeferredItem<BlockItem> ORE_NITER_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ORE_NITER);
    public static final DeferredItem<BlockItem> ORE_FLUORITE_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ORE_FLUORITE);

    // BlockItems - Storage
    public static final DeferredItem<BlockItem> STEEL_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.STEEL_BLOCK);
    public static final DeferredItem<BlockItem> TITANIUM_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.TITANIUM_BLOCK);
    public static final DeferredItem<BlockItem> LEAD_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.LEAD_BLOCK);
    public static final DeferredItem<BlockItem> RED_COPPER_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.RED_COPPER_BLOCK);

    // BlockItems - Networks & Machines
    public static final DeferredItem<BlockItem> RED_CABLE_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.RED_CABLE);
    public static final DeferredItem<BlockItem> FLUID_DUCT_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.FLUID_DUCT);
    public static final DeferredItem<BlockItem> BLAST_FURNACE_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.BLAST_FURNACE);
    public static final DeferredItem<BlockItem> COAL_GENERATOR_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.COAL_GENERATOR);
    public static final DeferredItem<BlockItem> ELECTRIC_FURNACE_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ELECTRIC_FURNACE);
    public static final DeferredItem<BlockItem> SHREDDER_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.SHREDDER);

    // BlockItems - Phase 3: RBMK & Turbine
    public static final DeferredItem<BlockItem> RBMK_FUEL_ROD_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.RBMK_FUEL_ROD);
    public static final DeferredItem<BlockItem> RBMK_CONTROL_ROD_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.RBMK_CONTROL_ROD);
    public static final DeferredItem<BlockItem> RBMK_BOILER_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.RBMK_BOILER);
    public static final DeferredItem<BlockItem> RBMK_MODERATOR_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.RBMK_MODERATOR);
    public static final DeferredItem<BlockItem> RBMK_REFLECTOR_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.RBMK_REFLECTOR);
    public static final DeferredItem<BlockItem> RBMK_BLANK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.RBMK_BLANK);
    public static final DeferredItem<BlockItem> STEAM_TURBINE_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.STEAM_TURBINE);

    // BlockItems - Phase 4: Fallout, Bombs & Launch Pad
    public static final DeferredItem<BlockItem> WASTE_TRINITITE_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.WASTE_TRINITITE);
    public static final DeferredItem<BlockItem> WASTE_GRASS_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.WASTE_GRASS);
    public static final DeferredItem<BlockItem> WASTE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.WASTE_BLOCK);
    public static final DeferredItem<BlockItem> NUKE_CHARGE_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.NUKE_CHARGE);
    public static final DeferredItem<BlockItem> NUKE_N2_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.NUKE_N2);
    public static final DeferredItem<BlockItem> NUKE_FATMAN_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.NUKE_FATMAN);
    public static final DeferredItem<BlockItem> NUKE_TSAR_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.NUKE_TSAR);
    public static final DeferredItem<BlockItem> LAUNCH_PAD_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.LAUNCH_PAD);

    // Tools
    public static final DeferredItem<GeigerCounterItem> GEIGER_COUNTER = ITEMS.register(
            "geiger_counter",
            () -> new GeigerCounterItem(new Item.Properties().stacksTo(1))
    );

    public static final DeferredItem<GuideBookItem> GUIDE_BOOK = ITEMS.register(
            "guide_book",
            () -> new GuideBookItem(new Item.Properties().stacksTo(1))
    );

    // Ingots
    public static final DeferredItem<Item> URANIUM_INGOT = simpleItem("uranium_ingot");
    public static final DeferredItem<Item> STEEL_INGOT = simpleItem("steel_ingot");
    public static final DeferredItem<Item> TITANIUM_INGOT = simpleItem("titanium_ingot");
    public static final DeferredItem<Item> LEAD_INGOT = simpleItem("lead_ingot");
    public static final DeferredItem<Item> RED_COPPER_INGOT = simpleItem("red_copper_ingot");
    public static final DeferredItem<Item> THORIUM_INGOT = simpleItem("thorium_ingot");
    public static final DeferredItem<Item> PLUTONIUM_INGOT = simpleItem("plutonium_ingot");
    public static final DeferredItem<Item> TUNGSTEN_INGOT = simpleItem("tungsten_ingot");

    // Minerals
    public static final DeferredItem<Item> SULFUR = simpleItem("sulfur");
    public static final DeferredItem<Item> FLUORITE = simpleItem("fluorite");

    // Powders
    public static final DeferredItem<Item> IRON_POWDER = simpleItem("iron_powder");
    public static final DeferredItem<Item> GOLD_POWDER = simpleItem("gold_powder");
    public static final DeferredItem<Item> COPPER_POWDER = simpleItem("copper_powder");
    public static final DeferredItem<Item> URANIUM_POWDER = simpleItem("uranium_powder");
    public static final DeferredItem<Item> TITANIUM_POWDER = simpleItem("titanium_powder");
    public static final DeferredItem<Item> LEAD_POWDER = simpleItem("lead_powder");
    public static final DeferredItem<Item> COAL_POWDER = simpleItem("coal_powder");

    // Plates & Components
    public static final DeferredItem<Item> IRON_PLATE = simpleItem("iron_plate");
    public static final DeferredItem<Item> STEEL_PLATE = simpleItem("steel_plate");
    public static final DeferredItem<Item> LEAD_PLATE = simpleItem("lead_plate");
    public static final DeferredItem<Item> TITANIUM_PLATE = simpleItem("titanium_plate");
    public static final DeferredItem<Item> RED_COPPER_WIRE = simpleItem("red_copper_wire");
    public static final DeferredItem<Item> COPPER_COIL = simpleItem("copper_coil");

    public static final DeferredItem<Item> TITANIUM_BLADE = ITEMS.register(
            "titanium_blade",
            () -> new Item(new Item.Properties().stacksTo(1).durability(256))
    );
    public static final DeferredItem<Item> TUNGSTEN_BLADE = ITEMS.register(
            "tungsten_blade",
            () -> new Item(new Item.Properties().stacksTo(1).durability(512))
    );

    // Phase 3: RBMK Fuel Rods
    public static final DeferredItem<RbmkFuelItem> RBMK_FUEL_UEU = ITEMS.register(
            "rbmk_fuel_ueu", () -> new RbmkFuelItem(1.0, 1.5, 2.5, 0.2f, 2000));
    public static final DeferredItem<RbmkFuelItem> RBMK_FUEL_MEU = ITEMS.register(
            "rbmk_fuel_meu", () -> new RbmkFuelItem(1.8, 3.0, 4.0, 0.6f, 3000));
    public static final DeferredItem<RbmkFuelItem> RBMK_FUEL_HEU235 = ITEMS.register(
            "rbmk_fuel_heu235", () -> new RbmkFuelItem(3.2, 6.0, 7.5, 1.8f, 4000));
    public static final DeferredItem<RbmkFuelItem> RBMK_FUEL_MOX = ITEMS.register(
            "rbmk_fuel_mox", () -> new RbmkFuelItem(2.6, 8.0, 6.0, 2.2f, 3500));

    public static final DeferredItem<Item> NUCLEAR_WASTE = simpleItem("nuclear_waste");
    public static final DeferredItem<Item> HAZMAT_CLOTH = simpleItem("hazmat_cloth");

    // Hazmat Suit
    public static final DeferredItem<ArmorItem> HAZMAT_HELMET = ITEMS.register(
            "hazmat_helmet", () -> new ArmorItem(ModArmorMaterials.HAZMAT, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(15))));
    public static final DeferredItem<ArmorItem> HAZMAT_CHESTPLATE = ITEMS.register(
            "hazmat_chestplate", () -> new ArmorItem(ModArmorMaterials.HAZMAT, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(15))));
    public static final DeferredItem<ArmorItem> HAZMAT_LEGGINGS = ITEMS.register(
            "hazmat_leggings", () -> new ArmorItem(ModArmorMaterials.HAZMAT, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(15))));
    public static final DeferredItem<ArmorItem> HAZMAT_BOOTS = ITEMS.register(
            "hazmat_boots", () -> new ArmorItem(ModArmorMaterials.HAZMAT, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(15))));

    // Medical
    public static final DeferredItem<RadAwayItem> RADAWAY = ITEMS.register(
            "radaway", () -> new RadAwayItem(150.0f, new Item.Properties().stacksTo(16)));
    public static final DeferredItem<RadAwayItem> RADAWAY_STRONG = ITEMS.register(
            "radaway_strong", () -> new RadAwayItem(500.0f, new Item.Properties().stacksTo(16)));

    // Phase 4: Weapons, Detonator, Designator & Missiles
    public static final DeferredItem<DetonatorItem> DETONATOR = ITEMS.register(
            "detonator", () -> new DetonatorItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<DesignatorItem> DESIGNATOR = ITEMS.register(
            "designator", () -> new DesignatorItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<MissileItem> MISSILE_GENERIC = ITEMS.register(
            "missile_generic", () -> new MissileItem(MissileItem.MissileType.HE, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<MissileItem> MISSILE_INCENDIARY = ITEMS.register(
            "missile_incendiary", () -> new MissileItem(MissileItem.MissileType.INCENDIARY, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<MissileItem> MISSILE_NUCLEAR = ITEMS.register(
            "missile_nuclear", () -> new MissileItem(MissileItem.MissileType.NUCLEAR, new Item.Properties().stacksTo(1)));

    // Phase 5: Power-Assisted Hazmat (PAA) Endgame Armor
    public static final DeferredItem<ArmorItem> HAZMAT_PAA_HELMET = ITEMS.register(
            "hazmat_paa_helmet", () -> new ArmorItem(ModArmorMaterials.HAZMAT_PAA, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(35))));
    public static final DeferredItem<ArmorItem> HAZMAT_PAA_CHESTPLATE = ITEMS.register(
            "hazmat_paa_chestplate", () -> new ArmorItem(ModArmorMaterials.HAZMAT_PAA, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(35))));
    public static final DeferredItem<ArmorItem> HAZMAT_PAA_LEGGINGS = ITEMS.register(
            "hazmat_paa_leggings", () -> new ArmorItem(ModArmorMaterials.HAZMAT_PAA, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(35))));
    public static final DeferredItem<ArmorItem> HAZMAT_PAA_BOOTS = ITEMS.register(
            "hazmat_paa_boots", () -> new ArmorItem(ModArmorMaterials.HAZMAT_PAA, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(35))));

    private static DeferredItem<Item> simpleItem(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private ModItems() {
    }
}

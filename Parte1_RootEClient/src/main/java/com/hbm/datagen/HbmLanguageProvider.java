package com.hbm.datagen;

import com.hbm.HbmMod;
import com.hbm.registry.ModBlocks;
import com.hbm.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class HbmLanguageProvider extends LanguageProvider {
    public HbmLanguageProvider(PackOutput output) {
        super(output, HbmMod.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.hbm.core", "HBM's NTM: Resources");
        add("itemGroup.hbm.machines", "HBM's NTM: Machines");
        add("itemGroup.hbm.nuclear", "HBM's NTM: Nuclear");
        add("itemGroup.hbm.weapons", "HBM's NTM: Weapons");

        // Core
        addBlock(ModBlocks.DUMMY_BLOCK, "Multiblock Dummy");
        addBlock(ModBlocks.ENERGY_BATTERY, "Energy Battery");
        addBlock(ModBlocks.URANIUM_BLOCK, "Block of Uranium");

        // Ores
        addBlock(ModBlocks.ORE_URANIUM, "Uranium Ore");
        addBlock(ModBlocks.ORE_TITANIUM, "Titanium Ore");
        addBlock(ModBlocks.ORE_LEAD, "Lead Ore");
        addBlock(ModBlocks.ORE_THORIUM, "Thorium Ore");
        addBlock(ModBlocks.ORE_TUNGSTEN, "Tungsten Ore");
        addBlock(ModBlocks.ORE_SULFUR, "Sulfur Ore");
        addBlock(ModBlocks.ORE_NITER, "Niter Ore");
        addBlock(ModBlocks.ORE_FLUORITE, "Fluorite Ore");

        // Storage
        addBlock(ModBlocks.STEEL_BLOCK, "Block of Steel");
        addBlock(ModBlocks.TITANIUM_BLOCK, "Block of Titanium");
        addBlock(ModBlocks.LEAD_BLOCK, "Block of Lead");
        addBlock(ModBlocks.RED_COPPER_BLOCK, "Block of Red Copper");

        // Networks & Machines
        addBlock(ModBlocks.RED_CABLE, "Red Copper Cable");
        addBlock(ModBlocks.FLUID_DUCT, "Fluid Duct");
        addBlock(ModBlocks.BLAST_FURNACE, "Blast Furnace");
        addBlock(ModBlocks.COAL_GENERATOR, "Coal Generator");
        addBlock(ModBlocks.ELECTRIC_FURNACE, "Electric Furnace");
        addBlock(ModBlocks.SHREDDER, "Shredder");

        // Tools
        addItem(ModItems.GEIGER_COUNTER, "Handheld Geiger Counter");
        addItem(ModItems.GUIDE_BOOK, "HBM's NTM Guide Book");

        // Ingots
        addItem(ModItems.URANIUM_INGOT, "Uranium Ingot");
        addItem(ModItems.STEEL_INGOT, "Steel Ingot");
        addItem(ModItems.TITANIUM_INGOT, "Titanium Ingot");
        addItem(ModItems.LEAD_INGOT, "Lead Ingot");
        addItem(ModItems.RED_COPPER_INGOT, "Red Copper Ingot");
        addItem(ModItems.THORIUM_INGOT, "Thorium Ingot");
        addItem(ModItems.PLUTONIUM_INGOT, "Plutonium Ingot");
        addItem(ModItems.TUNGSTEN_INGOT, "Tungsten Ingot");

        // Minerals
        addItem(ModItems.SULFUR, "Sulfur");
        addItem(ModItems.FLUORITE, "Fluorite");

        // Powders
        addItem(ModItems.IRON_POWDER, "Iron Powder");
        addItem(ModItems.GOLD_POWDER, "Gold Powder");
        addItem(ModItems.COPPER_POWDER, "Copper Powder");
        addItem(ModItems.URANIUM_POWDER, "Uranium Powder");
        addItem(ModItems.TITANIUM_POWDER, "Titanium Powder");
        addItem(ModItems.LEAD_POWDER, "Lead Powder");
        addItem(ModItems.COAL_POWDER, "Coal Powder");

        // Plates & Components
        addItem(ModItems.IRON_PLATE, "Iron Plate");
        addItem(ModItems.STEEL_PLATE, "Steel Plate");
        addItem(ModItems.LEAD_PLATE, "Lead Plate");
        addItem(ModItems.TITANIUM_PLATE, "Titanium Plate");
        addItem(ModItems.RED_COPPER_WIRE, "Red Copper Wire");
        addItem(ModItems.COPPER_COIL, "Copper Coil");
        addItem(ModItems.TITANIUM_BLADE, "Titanium Shredder Blade");
        addItem(ModItems.TUNGSTEN_BLADE, "Tungsten Shredder Blade");

        // Phase 3: RBMK, Turbine, Hazmat & Medical
        addBlock(ModBlocks.RBMK_FUEL_ROD, "RBMK Fuel Channel");
        addBlock(ModBlocks.RBMK_CONTROL_ROD, "RBMK Control Rod");
        addBlock(ModBlocks.RBMK_BOILER, "RBMK Steam Channel");
        addBlock(ModBlocks.RBMK_MODERATOR, "RBMK Graphite Moderator");
        addBlock(ModBlocks.RBMK_REFLECTOR, "RBMK Neutron Reflector");
        addBlock(ModBlocks.RBMK_BLANK, "RBMK Structural Column");
        addBlock(ModBlocks.STEAM_TURBINE, "Industrial Steam Turbine");

        add("fluid.hbm.steam", "Steam");
        addItem(ModItems.RBMK_FUEL_UEU, "RBMK Fuel Rod (UEU)");
        addItem(ModItems.RBMK_FUEL_MEU, "RBMK Fuel Rod (MEU)");
        addItem(ModItems.RBMK_FUEL_HEU235, "RBMK Fuel Rod (HEU-235)");
        addItem(ModItems.RBMK_FUEL_MOX, "RBMK Fuel Rod (MOX)");
        addItem(ModItems.NUCLEAR_WASTE, "Nuclear Waste");
        addItem(ModItems.HAZMAT_CLOTH, "Hazmat Cloth");
        addItem(ModItems.HAZMAT_HELMET, "Hazmat Helmet");
        addItem(ModItems.HAZMAT_CHESTPLATE, "Hazmat Chestplate");
        addItem(ModItems.HAZMAT_LEGGINGS, "Hazmat Leggings");
        addItem(ModItems.HAZMAT_BOOTS, "Hazmat Boots");
        addItem(ModItems.RADAWAY, "RadAway");
        addItem(ModItems.RADAWAY_STRONG, "Strong RadAway");

        // Phase 4 & 5: Fallout, Bombs, Missiles & PAA Armor
        addBlock(ModBlocks.WASTE_TRINITITE, "Trinitite");
        addBlock(ModBlocks.WASTE_GRASS, "Dead Fallout Grass");
        addBlock(ModBlocks.WASTE_BLOCK, "Block of Nuclear Waste");
        addBlock(ModBlocks.NUKE_CHARGE, "Nuclear Charge");
        addBlock(ModBlocks.NUKE_N2, "N2 Thermobaric Mine");
        addBlock(ModBlocks.NUKE_FATMAN, "Fat Man Warhead");
        addBlock(ModBlocks.NUKE_TSAR, "Tsar Bomba");
        addBlock(ModBlocks.LAUNCH_PAD, "Ballistic Launch Pad");

        addItem(ModItems.DETONATOR, "Remote Detonator");
        addItem(ModItems.DESIGNATOR, "Target Designator");
        addItem(ModItems.MISSILE_GENERIC, "HE Missile");
        addItem(ModItems.MISSILE_INCENDIARY, "Incendiary Missile");
        addItem(ModItems.MISSILE_NUCLEAR, "Nuclear Missile");

        addItem(ModItems.HAZMAT_PAA_HELMET, "PAA Hazmat Helmet");
        addItem(ModItems.HAZMAT_PAA_CHESTPLATE, "PAA Hazmat Chestplate");
        addItem(ModItems.HAZMAT_PAA_LEGGINGS, "PAA Hazmat Leggings");
        addItem(ModItems.HAZMAT_PAA_BOOTS, "PAA Hazmat Boots");
    }
}

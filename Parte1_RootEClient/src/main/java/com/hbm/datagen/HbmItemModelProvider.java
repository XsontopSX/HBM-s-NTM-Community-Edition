package com.hbm.datagen;

import com.hbm.HbmMod;
import com.hbm.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class HbmItemModelProvider extends ItemModelProvider {
    public HbmItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, HbmMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.GEIGER_COUNTER.get());
        basicItem(ModItems.GUIDE_BOOK.get());

        // Ingots
        basicItem(ModItems.URANIUM_INGOT.get());
        basicItem(ModItems.STEEL_INGOT.get());
        basicItem(ModItems.TITANIUM_INGOT.get());
        basicItem(ModItems.LEAD_INGOT.get());
        basicItem(ModItems.RED_COPPER_INGOT.get());
        basicItem(ModItems.THORIUM_INGOT.get());
        basicItem(ModItems.PLUTONIUM_INGOT.get());
        basicItem(ModItems.TUNGSTEN_INGOT.get());

        // Minerals
        basicItem(ModItems.SULFUR.get());
        basicItem(ModItems.FLUORITE.get());

        // Powders
        basicItem(ModItems.IRON_POWDER.get());
        basicItem(ModItems.GOLD_POWDER.get());
        basicItem(ModItems.COPPER_POWDER.get());
        basicItem(ModItems.URANIUM_POWDER.get());
        basicItem(ModItems.TITANIUM_POWDER.get());
        basicItem(ModItems.LEAD_POWDER.get());
        basicItem(ModItems.COAL_POWDER.get());

        // Plates & Components
        basicItem(ModItems.IRON_PLATE.get());
        basicItem(ModItems.STEEL_PLATE.get());
        basicItem(ModItems.LEAD_PLATE.get());
        basicItem(ModItems.TITANIUM_PLATE.get());
        basicItem(ModItems.RED_COPPER_WIRE.get());
        basicItem(ModItems.COPPER_COIL.get());
        basicItem(ModItems.TITANIUM_BLADE.get());
        basicItem(ModItems.TUNGSTEN_BLADE.get());

        // Phase 3: Nuclear & Safety
        basicItem(ModItems.RBMK_FUEL_UEU.get());
        basicItem(ModItems.RBMK_FUEL_MEU.get());
        basicItem(ModItems.RBMK_FUEL_HEU235.get());
        basicItem(ModItems.RBMK_FUEL_MOX.get());
        basicItem(ModItems.NUCLEAR_WASTE.get());
        basicItem(ModItems.HAZMAT_CLOTH.get());
        basicItem(ModItems.HAZMAT_HELMET.get());
        basicItem(ModItems.HAZMAT_CHESTPLATE.get());
        basicItem(ModItems.HAZMAT_LEGGINGS.get());
        basicItem(ModItems.HAZMAT_BOOTS.get());
        basicItem(ModItems.RADAWAY.get());
        basicItem(ModItems.RADAWAY_STRONG.get());

        // Phase 4 & 5: Weapons, Missiles & PAA Armor
        basicItem(ModItems.DETONATOR.get());
        basicItem(ModItems.DESIGNATOR.get());
        basicItem(ModItems.MISSILE_GENERIC.get());
        basicItem(ModItems.MISSILE_INCENDIARY.get());
        basicItem(ModItems.MISSILE_NUCLEAR.get());
        basicItem(ModItems.HAZMAT_PAA_HELMET.get());
        basicItem(ModItems.HAZMAT_PAA_CHESTPLATE.get());
        basicItem(ModItems.HAZMAT_PAA_LEGGINGS.get());
        basicItem(ModItems.HAZMAT_PAA_BOOTS.get());
    }
}

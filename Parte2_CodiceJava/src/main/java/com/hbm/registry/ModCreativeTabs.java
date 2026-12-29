package com.hbm.registry;

import com.hbm.HbmMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HbmMod.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HBM_CORE_TAB =
            CREATIVE_MODE_TABS.register("hbm_core", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.hbm.core"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> ModItems.GEIGER_COUNTER.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.GUIDE_BOOK.get());
                        output.accept(ModItems.GEIGER_COUNTER.get());
                        // Ores
                        output.accept(ModItems.ORE_URANIUM_ITEM.get());
                        output.accept(ModItems.ORE_TITANIUM_ITEM.get());
                        output.accept(ModItems.ORE_LEAD_ITEM.get());
                        output.accept(ModItems.ORE_THORIUM_ITEM.get());
                        output.accept(ModItems.ORE_TUNGSTEN_ITEM.get());
                        output.accept(ModItems.ORE_SULFUR_ITEM.get());
                        output.accept(ModItems.ORE_NITER_ITEM.get());
                        output.accept(ModItems.ORE_FLUORITE_ITEM.get());
                        // Ingots & Minerals
                        output.accept(ModItems.URANIUM_INGOT.get());
                        output.accept(ModItems.STEEL_INGOT.get());
                        output.accept(ModItems.TITANIUM_INGOT.get());
                        output.accept(ModItems.LEAD_INGOT.get());
                        output.accept(ModItems.RED_COPPER_INGOT.get());
                        output.accept(ModItems.THORIUM_INGOT.get());
                        output.accept(ModItems.PLUTONIUM_INGOT.get());
                        output.accept(ModItems.TUNGSTEN_INGOT.get());
                        output.accept(ModItems.SULFUR.get());
                        output.accept(ModItems.FLUORITE.get());
                        // Powders
                        output.accept(ModItems.IRON_POWDER.get());
                        output.accept(ModItems.GOLD_POWDER.get());
                        output.accept(ModItems.COPPER_POWDER.get());
                        output.accept(ModItems.URANIUM_POWDER.get());
                        output.accept(ModItems.TITANIUM_POWDER.get());
                        output.accept(ModItems.LEAD_POWDER.get());
                        output.accept(ModItems.COAL_POWDER.get());
                        // Components
                        output.accept(ModItems.IRON_PLATE.get());
                        output.accept(ModItems.STEEL_PLATE.get());
                        output.accept(ModItems.LEAD_PLATE.get());
                        output.accept(ModItems.TITANIUM_PLATE.get());
                        output.accept(ModItems.RED_COPPER_WIRE.get());
                        output.accept(ModItems.COPPER_COIL.get());
                        output.accept(ModItems.TITANIUM_BLADE.get());
                        output.accept(ModItems.TUNGSTEN_BLADE.get());
                        // Storage Blocks
                        output.accept(ModItems.URANIUM_BLOCK_ITEM.get());
                        output.accept(ModItems.STEEL_BLOCK_ITEM.get());
                        output.accept(ModItems.TITANIUM_BLOCK_ITEM.get());
                        output.accept(ModItems.LEAD_BLOCK_ITEM.get());
                        output.accept(ModItems.RED_COPPER_BLOCK_ITEM.get());
                    })
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HBM_MACHINES_TAB =
            CREATIVE_MODE_TABS.register("hbm_machines", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.hbm.machines"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> ModItems.SHREDDER_ITEM.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.BLAST_FURNACE_ITEM.get());
                        output.accept(ModItems.COAL_GENERATOR_ITEM.get());
                        output.accept(ModItems.ELECTRIC_FURNACE_ITEM.get());
                        output.accept(ModItems.SHREDDER_ITEM.get());
                        output.accept(ModItems.ENERGY_BATTERY_ITEM.get());
                        output.accept(ModItems.RED_CABLE_ITEM.get());
                        output.accept(ModItems.FLUID_DUCT_ITEM.get());
                    })
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HBM_NUCLEAR_TAB =
            CREATIVE_MODE_TABS.register("hbm_nuclear", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.hbm.nuclear"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> ModItems.RBMK_FUEL_HEU235.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.RBMK_FUEL_ROD_ITEM.get());
                        output.accept(ModItems.RBMK_CONTROL_ROD_ITEM.get());
                        output.accept(ModItems.RBMK_BOILER_ITEM.get());
                        output.accept(ModItems.RBMK_MODERATOR_ITEM.get());
                        output.accept(ModItems.RBMK_REFLECTOR_ITEM.get());
                        output.accept(ModItems.RBMK_BLANK_ITEM.get());
                        output.accept(ModItems.STEAM_TURBINE_ITEM.get());
                        output.accept(ModItems.RBMK_FUEL_UEU.get());
                        output.accept(ModItems.RBMK_FUEL_MEU.get());
                        output.accept(ModItems.RBMK_FUEL_HEU235.get());
                        output.accept(ModItems.RBMK_FUEL_MOX.get());
                        output.accept(ModItems.NUCLEAR_WASTE.get());
                        output.accept(ModItems.HAZMAT_CLOTH.get());
                        output.accept(ModItems.HAZMAT_HELMET.get());
                        output.accept(ModItems.HAZMAT_CHESTPLATE.get());
                        output.accept(ModItems.HAZMAT_LEGGINGS.get());
                        output.accept(ModItems.HAZMAT_BOOTS.get());
                        output.accept(ModItems.RADAWAY.get());
                        output.accept(ModItems.RADAWAY_STRONG.get());
                    })
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HBM_WEAPONS_TAB =
            CREATIVE_MODE_TABS.register("hbm_weapons", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.hbm.weapons"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> ModItems.NUKE_FATMAN_ITEM.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.NUKE_CHARGE_ITEM.get());
                        output.accept(ModItems.NUKE_N2_ITEM.get());
                        output.accept(ModItems.NUKE_FATMAN_ITEM.get());
                        output.accept(ModItems.NUKE_TSAR_ITEM.get());
                        output.accept(ModItems.DETONATOR.get());
                        output.accept(ModItems.DESIGNATOR.get());
                        output.accept(ModItems.LAUNCH_PAD_ITEM.get());
                        output.accept(ModItems.MISSILE_GENERIC.get());
                        output.accept(ModItems.MISSILE_INCENDIARY.get());
                        output.accept(ModItems.MISSILE_NUCLEAR.get());
                        output.accept(ModItems.WASTE_TRINITITE_ITEM.get());
                        output.accept(ModItems.WASTE_GRASS_ITEM.get());
                        output.accept(ModItems.WASTE_BLOCK_ITEM.get());
                        output.accept(ModItems.HAZMAT_PAA_HELMET.get());
                        output.accept(ModItems.HAZMAT_PAA_CHESTPLATE.get());
                        output.accept(ModItems.HAZMAT_PAA_LEGGINGS.get());
                        output.accept(ModItems.HAZMAT_PAA_BOOTS.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }
}

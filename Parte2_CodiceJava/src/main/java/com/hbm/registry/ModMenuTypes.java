package com.hbm.registry;

import com.hbm.HbmMod;
import com.hbm.menu.BlastFurnaceMenu;
import com.hbm.menu.CoalGeneratorMenu;
import com.hbm.menu.ElectricFurnaceMenu;
import com.hbm.menu.LaunchPadMenu;
import com.hbm.menu.RbmkBoilerMenu;
import com.hbm.menu.RbmkFuelRodMenu;
import com.hbm.menu.ShredderMenu;
import com.hbm.menu.SteamTurbineMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, HbmMod.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<BlastFurnaceMenu>> BLAST_FURNACE_MENU =
            MENUS.register("blast_furnace", () -> IMenuTypeExtension.create(BlastFurnaceMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<CoalGeneratorMenu>> COAL_GENERATOR_MENU =
            MENUS.register("coal_generator", () -> IMenuTypeExtension.create(CoalGeneratorMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<ElectricFurnaceMenu>> ELECTRIC_FURNACE_MENU =
            MENUS.register("electric_furnace", () -> IMenuTypeExtension.create(ElectricFurnaceMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<ShredderMenu>> SHREDDER_MENU =
            MENUS.register("shredder", () -> IMenuTypeExtension.create(ShredderMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<RbmkFuelRodMenu>> RBMK_FUEL_ROD_MENU =
            MENUS.register("rbmk_fuel_rod", () -> IMenuTypeExtension.create(RbmkFuelRodMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<RbmkBoilerMenu>> RBMK_BOILER_MENU =
            MENUS.register("rbmk_boiler", () -> IMenuTypeExtension.create(RbmkBoilerMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<SteamTurbineMenu>> STEAM_TURBINE_MENU =
            MENUS.register("steam_turbine", () -> IMenuTypeExtension.create(SteamTurbineMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<LaunchPadMenu>> LAUNCH_PAD_MENU =
            MENUS.register("launch_pad", () -> IMenuTypeExtension.create(LaunchPadMenu::new));

    private ModMenuTypes() {
    }
}

package com.hbm.client;

import com.hbm.HbmMod;
import com.hbm.client.renderer.BallisticMissileRenderer;
import com.hbm.client.screen.BlastFurnaceScreen;
import com.hbm.client.screen.CoalGeneratorScreen;
import com.hbm.client.screen.ElectricFurnaceScreen;
import com.hbm.client.screen.LaunchPadScreen;
import com.hbm.client.screen.RbmkBoilerScreen;
import com.hbm.client.screen.RbmkFuelRodScreen;
import com.hbm.client.screen.ShredderScreen;
import com.hbm.client.screen.SteamTurbineScreen;
import com.hbm.registry.ModEntities;
import com.hbm.registry.ModMenuTypes;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = HbmMod.MOD_ID, value = Dist.CLIENT)
public final class HbmClientEvents {
    private HbmClientEvents() {
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.BLAST_FURNACE_MENU.get(), BlastFurnaceScreen::new);
        event.register(ModMenuTypes.COAL_GENERATOR_MENU.get(), CoalGeneratorScreen::new);
        event.register(ModMenuTypes.ELECTRIC_FURNACE_MENU.get(), ElectricFurnaceScreen::new);
        event.register(ModMenuTypes.SHREDDER_MENU.get(), ShredderScreen::new);
        event.register(ModMenuTypes.RBMK_FUEL_ROD_MENU.get(), RbmkFuelRodScreen::new);
        event.register(ModMenuTypes.RBMK_BOILER_MENU.get(), RbmkBoilerScreen::new);
        event.register(ModMenuTypes.STEAM_TURBINE_MENU.get(), SteamTurbineScreen::new);
        event.register(ModMenuTypes.LAUNCH_PAD_MENU.get(), LaunchPadScreen::new);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.BALLISTIC_MISSILE.get(), BallisticMissileRenderer::new);
    }

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath(HbmMod.MOD_ID, "radiation_hud"),
                RadiationHudOverlay::render
        );
    }
}

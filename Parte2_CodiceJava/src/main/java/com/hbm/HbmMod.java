package com.hbm;

import com.hbm.datagen.HbmDataGenerators;
import com.hbm.explosion.NuclearExplosionManager;
import com.hbm.network.ModNetworking;
import com.hbm.radiation.RadiationEvents;
import com.hbm.registry.ModArmorMaterials;
import com.hbm.registry.ModAttachments;
import com.hbm.registry.ModBlockEntities;
import com.hbm.registry.ModBlocks;
import com.hbm.registry.ModCapabilities;
import com.hbm.registry.ModCreativeTabs;
import com.hbm.registry.ModDataComponents;
import com.hbm.registry.ModEntities;
import com.hbm.registry.ModFluids;
import com.hbm.registry.ModItems;
import com.hbm.registry.ModMenuTypes;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(HbmMod.MOD_ID)
public class HbmMod {
    public static final String MOD_ID = "hbm";
    public static final Logger LOGGER = LogUtils.getLogger();

    public HbmMod(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        ModAttachments.ATTACHMENT_TYPES.register(modEventBus);
        ModDataComponents.DATA_COMPONENTS.register(modEventBus);
        ModMenuTypes.MENUS.register(modEventBus);
        ModFluids.FLUID_TYPES.register(modEventBus);
        ModFluids.FLUIDS.register(modEventBus);
        ModArmorMaterials.ARMOR_MATERIALS.register(modEventBus);
        ModEntities.ENTITIES.register(modEventBus);

        modEventBus.addListener(ModCapabilities::registerCapabilities);
        modEventBus.addListener(ModNetworking::registerPayloads);
        modEventBus.addListener(HbmDataGenerators::gatherData);

        NeoForge.EVENT_BUS.register(new RadiationEvents());
        NeoForge.EVENT_BUS.register(new NuclearExplosionManager());

        LOGGER.info("HBM's Nuclear Tech Mod (NeoForge 1.21.1) core initialized.");
    }
}

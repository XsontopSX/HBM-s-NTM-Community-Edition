package com.hbm.registry;

import com.hbm.HbmMod;
import com.hbm.block.entity.BlastFurnaceBlockEntity;
import com.hbm.block.entity.CoalGeneratorBlockEntity;
import com.hbm.block.entity.ElectricFurnaceBlockEntity;
import com.hbm.block.entity.EnergyBatteryBlockEntity;
import com.hbm.block.entity.FluidDuctBlockEntity;
import com.hbm.block.entity.LaunchPadBlockEntity;
import com.hbm.block.entity.RedCableBlockEntity;
import com.hbm.block.entity.ShredderBlockEntity;
import com.hbm.block.entity.SteamTurbineBlockEntity;
import com.hbm.block.entity.UraniumBlockEntity;
import com.hbm.multiblock.DummyBlockEntity;
import com.hbm.rbmk.RbmkBlankBlockEntity;
import com.hbm.rbmk.RbmkBoilerBlockEntity;
import com.hbm.rbmk.RbmkControlRodBlockEntity;
import com.hbm.rbmk.RbmkFuelRodBlockEntity;
import com.hbm.rbmk.RbmkModeratorBlockEntity;
import com.hbm.rbmk.RbmkReflectorBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, HbmMod.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DummyBlockEntity>> DUMMY_BE =
            BLOCK_ENTITY_TYPES.register("dummy_block",
                    () -> BlockEntityType.Builder.of(DummyBlockEntity::new, ModBlocks.DUMMY_BLOCK.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyBatteryBlockEntity>> ENERGY_BATTERY_BE =
            BLOCK_ENTITY_TYPES.register("energy_battery",
                    () -> BlockEntityType.Builder.of(EnergyBatteryBlockEntity::new, ModBlocks.ENERGY_BATTERY.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<UraniumBlockEntity>> URANIUM_BLOCK_BE =
            BLOCK_ENTITY_TYPES.register("uranium_block",
                    () -> BlockEntityType.Builder.of(UraniumBlockEntity::new, ModBlocks.URANIUM_BLOCK.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RedCableBlockEntity>> RED_CABLE_BE =
            BLOCK_ENTITY_TYPES.register("red_cable",
                    () -> BlockEntityType.Builder.of(RedCableBlockEntity::new, ModBlocks.RED_CABLE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FluidDuctBlockEntity>> FLUID_DUCT_BE =
            BLOCK_ENTITY_TYPES.register("fluid_duct",
                    () -> BlockEntityType.Builder.of(FluidDuctBlockEntity::new, ModBlocks.FLUID_DUCT.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlastFurnaceBlockEntity>> BLAST_FURNACE_BE =
            BLOCK_ENTITY_TYPES.register("blast_furnace",
                    () -> BlockEntityType.Builder.of(BlastFurnaceBlockEntity::new, ModBlocks.BLAST_FURNACE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CoalGeneratorBlockEntity>> COAL_GENERATOR_BE =
            BLOCK_ENTITY_TYPES.register("coal_generator",
                    () -> BlockEntityType.Builder.of(CoalGeneratorBlockEntity::new, ModBlocks.COAL_GENERATOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectricFurnaceBlockEntity>> ELECTRIC_FURNACE_BE =
            BLOCK_ENTITY_TYPES.register("electric_furnace",
                    () -> BlockEntityType.Builder.of(ElectricFurnaceBlockEntity::new, ModBlocks.ELECTRIC_FURNACE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ShredderBlockEntity>> SHREDDER_BE =
            BLOCK_ENTITY_TYPES.register("shredder",
                    () -> BlockEntityType.Builder.of(ShredderBlockEntity::new, ModBlocks.SHREDDER.get()).build(null));

    // Phase 3: RBMK & Steam Turbine
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RbmkFuelRodBlockEntity>> RBMK_FUEL_ROD_BE =
            BLOCK_ENTITY_TYPES.register("rbmk_fuel_rod",
                    () -> BlockEntityType.Builder.of(RbmkFuelRodBlockEntity::new, ModBlocks.RBMK_FUEL_ROD.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RbmkControlRodBlockEntity>> RBMK_CONTROL_ROD_BE =
            BLOCK_ENTITY_TYPES.register("rbmk_control_rod",
                    () -> BlockEntityType.Builder.of(RbmkControlRodBlockEntity::new, ModBlocks.RBMK_CONTROL_ROD.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RbmkBoilerBlockEntity>> RBMK_BOILER_BE =
            BLOCK_ENTITY_TYPES.register("rbmk_boiler",
                    () -> BlockEntityType.Builder.of(RbmkBoilerBlockEntity::new, ModBlocks.RBMK_BOILER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RbmkModeratorBlockEntity>> RBMK_MODERATOR_BE =
            BLOCK_ENTITY_TYPES.register("rbmk_moderator",
                    () -> BlockEntityType.Builder.of(RbmkModeratorBlockEntity::new, ModBlocks.RBMK_MODERATOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RbmkReflectorBlockEntity>> RBMK_REFLECTOR_BE =
            BLOCK_ENTITY_TYPES.register("rbmk_reflector",
                    () -> BlockEntityType.Builder.of(RbmkReflectorBlockEntity::new, ModBlocks.RBMK_REFLECTOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RbmkBlankBlockEntity>> RBMK_BLANK_BE =
            BLOCK_ENTITY_TYPES.register("rbmk_blank",
                    () -> BlockEntityType.Builder.of(RbmkBlankBlockEntity::new, ModBlocks.RBMK_BLANK.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SteamTurbineBlockEntity>> STEAM_TURBINE_BE =
            BLOCK_ENTITY_TYPES.register("steam_turbine",
                    () -> BlockEntityType.Builder.of(SteamTurbineBlockEntity::new, ModBlocks.STEAM_TURBINE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LaunchPadBlockEntity>> LAUNCH_PAD_BE =
            BLOCK_ENTITY_TYPES.register("launch_pad",
                    () -> BlockEntityType.Builder.of(LaunchPadBlockEntity::new, ModBlocks.LAUNCH_PAD.get()).build(null));

    private ModBlockEntities() {
    }
}

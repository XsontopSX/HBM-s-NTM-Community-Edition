package com.hbm.registry;

import com.hbm.HbmMod;
import com.hbm.block.BlastFurnaceBlock;
import com.hbm.block.CoalGeneratorBlock;
import com.hbm.block.ElectricFurnaceBlock;
import com.hbm.block.EnergyBatteryBlock;
import com.hbm.block.FluidDuctBlock;
import com.hbm.block.LaunchPadBlock;
import com.hbm.block.NuclearBombBlock;
import com.hbm.block.RedCableBlock;
import com.hbm.block.ShredderBlock;
import com.hbm.block.SteamTurbineBlock;
import com.hbm.block.UraniumBlock;
import com.hbm.multiblock.DummyBlock;
import com.hbm.rbmk.RbmkBlankBlock;
import com.hbm.rbmk.RbmkBoilerBlock;
import com.hbm.rbmk.RbmkControlRodBlock;
import com.hbm.rbmk.RbmkFuelRodBlock;
import com.hbm.rbmk.RbmkModeratorBlock;
import com.hbm.rbmk.RbmkReflectorBlock;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(HbmMod.MOD_ID);

    // Core & Multiblock
    public static final DeferredBlock<DummyBlock> DUMMY_BLOCK = BLOCKS.register(
            "dummy_block",
            () -> new DummyBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .noOcclusion()
                    .noLootTable())
    );

    public static final DeferredBlock<EnergyBatteryBlock> ENERGY_BATTERY = BLOCKS.register(
            "energy_battery",
            () -> new EnergyBatteryBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops())
    );

    public static final DeferredBlock<UraniumBlock> URANIUM_BLOCK = BLOCKS.register(
            "uranium_block",
            () -> new UraniumBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(5.0f, 10.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops())
    );

    // Ores
    public static final DeferredBlock<Block> ORE_URANIUM = registerOre("ore_uranium");
    public static final DeferredBlock<Block> ORE_TITANIUM = registerOre("ore_titanium");
    public static final DeferredBlock<Block> ORE_LEAD = registerOre("ore_lead");
    public static final DeferredBlock<Block> ORE_THORIUM = registerOre("ore_thorium");
    public static final DeferredBlock<Block> ORE_TUNGSTEN = registerOre("ore_tungsten");
    public static final DeferredBlock<DropExperienceBlock> ORE_SULFUR = BLOCKS.register(
            "ore_sulfur",
            () -> new DropExperienceBlock(UniformInt.of(1, 3), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0f, 3.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops())
    );
    public static final DeferredBlock<Block> ORE_NITER = registerOre("ore_niter");
    public static final DeferredBlock<DropExperienceBlock> ORE_FLUORITE = BLOCKS.register(
            "ore_fluorite",
            () -> new DropExperienceBlock(UniformInt.of(1, 3), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0f, 3.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops())
    );

    // Storage Blocks
    public static final DeferredBlock<Block> STEEL_BLOCK = registerMetalBlock("steel_block", MapColor.COLOR_GRAY);
    public static final DeferredBlock<Block> TITANIUM_BLOCK = registerMetalBlock("titanium_block", MapColor.COLOR_LIGHT_GRAY);
    public static final DeferredBlock<Block> LEAD_BLOCK = registerMetalBlock("lead_block", MapColor.COLOR_BLUE);
    public static final DeferredBlock<Block> RED_COPPER_BLOCK = registerMetalBlock("red_copper_block", MapColor.COLOR_ORANGE);

    // Transport Networks
    public static final DeferredBlock<RedCableBlock> RED_CABLE = BLOCKS.register(
            "red_cable",
            () -> new RedCableBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(1.5f, 3.0f)
                    .sound(SoundType.METAL)
                    .noOcclusion())
    );

    public static final DeferredBlock<FluidDuctBlock> FLUID_DUCT = BLOCKS.register(
            "fluid_duct",
            () -> new FluidDuctBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.METAL)
                    .noOcclusion())
    );

    // Early-Game Machines
    public static final DeferredBlock<BlastFurnaceBlock> BLAST_FURNACE = BLOCKS.register(
            "blast_furnace",
            () -> new BlastFurnaceBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(4.0f, 6.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> state.getValue(BlastFurnaceBlock.LIT) ? 13 : 0))
    );

    public static final DeferredBlock<CoalGeneratorBlock> COAL_GENERATOR = BLOCKS.register(
            "coal_generator",
            () -> new CoalGeneratorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(4.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> state.getValue(CoalGeneratorBlock.LIT) ? 13 : 0))
    );

    public static final DeferredBlock<ElectricFurnaceBlock> ELECTRIC_FURNACE = BLOCKS.register(
            "electric_furnace",
            () -> new ElectricFurnaceBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(4.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> state.getValue(ElectricFurnaceBlock.LIT) ? 10 : 0))
    );

    public static final DeferredBlock<ShredderBlock> SHREDDER = BLOCKS.register(
            "shredder",
            () -> new ShredderBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops())
    );

    // Phase 3: RBMK Modular Columns & Steam Turbine
    public static final DeferredBlock<RbmkFuelRodBlock> RBMK_FUEL_ROD = BLOCKS.register(
            "rbmk_fuel_rod",
            () -> new RbmkFuelRodBlock(rbmkProps())
    );
    public static final DeferredBlock<RbmkControlRodBlock> RBMK_CONTROL_ROD = BLOCKS.register(
            "rbmk_control_rod",
            () -> new RbmkControlRodBlock(rbmkProps())
    );
    public static final DeferredBlock<RbmkBoilerBlock> RBMK_BOILER = BLOCKS.register(
            "rbmk_boiler",
            () -> new RbmkBoilerBlock(rbmkProps())
    );
    public static final DeferredBlock<RbmkModeratorBlock> RBMK_MODERATOR = BLOCKS.register(
            "rbmk_moderator",
            () -> new RbmkModeratorBlock(rbmkProps())
    );
    public static final DeferredBlock<RbmkReflectorBlock> RBMK_REFLECTOR = BLOCKS.register(
            "rbmk_reflector",
            () -> new RbmkReflectorBlock(rbmkProps())
    );
    public static final DeferredBlock<RbmkBlankBlock> RBMK_BLANK = BLOCKS.register(
            "rbmk_blank",
            () -> new RbmkBlankBlock(rbmkProps())
    );

    public static final DeferredBlock<SteamTurbineBlock> STEAM_TURBINE = BLOCKS.register(
            "steam_turbine",
            () -> new SteamTurbineBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(6.0f, 10.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops())
    );

    // Phase 4: Fallout, Nuclear Bombs & Missile Launch Pad
    public static final DeferredBlock<Block> WASTE_TRINITITE = BLOCKS.register(
            "waste_trinitite",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .strength(2.5f, 6.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops())
    );
    public static final DeferredBlock<Block> WASTE_GRASS = BLOCKS.register(
            "waste_grass",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(0.8f, 1.0f)
                    .sound(SoundType.GRASS))
    );
    public static final DeferredBlock<Block> WASTE_BLOCK = BLOCKS.register(
            "waste_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(4.0f, 8.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops())
    );

    public static final DeferredBlock<NuclearBombBlock> NUKE_CHARGE = BLOCKS.register(
            "nuke_charge",
            () -> new NuclearBombBlock(22, 150.0f, false, true, bombProps()));
    public static final DeferredBlock<NuclearBombBlock> NUKE_N2 = BLOCKS.register(
            "nuke_n2",
            () -> new NuclearBombBlock(30, 0.0f, true, false, bombProps()));
    public static final DeferredBlock<NuclearBombBlock> NUKE_FATMAN = BLOCKS.register(
            "nuke_fatman",
            () -> new NuclearBombBlock(40, 400.0f, false, true, bombProps()));
    public static final DeferredBlock<NuclearBombBlock> NUKE_TSAR = BLOCKS.register(
            "nuke_tsar",
            () -> new NuclearBombBlock(60, 1000.0f, true, true, bombProps()));

    public static final DeferredBlock<LaunchPadBlock> LAUNCH_PAD = BLOCKS.register(
            "launch_pad",
            () -> new LaunchPadBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(6.0f, 12.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops())
    );

    private static BlockBehaviour.Properties bombProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_GRAY)
                .strength(3.0f, 5.0f)
                .sound(SoundType.METAL)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties rbmkProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_GRAY)
                .strength(8.0f, 20.0f)
                .sound(SoundType.METAL)
                .requiresCorrectToolForDrops();
    }

    private static DeferredBlock<Block> registerOre(String name) {
        return BLOCKS.register(name, () -> new Block(BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .strength(3.0f, 3.0f)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops()));
    }

    private static DeferredBlock<Block> registerMetalBlock(String name, MapColor color) {
        return BLOCKS.register(name, () -> new Block(BlockBehaviour.Properties.of()
                .mapColor(color)
                .strength(5.0f, 6.0f)
                .sound(SoundType.METAL)
                .requiresCorrectToolForDrops()));
    }

    private ModBlocks() {
    }
}

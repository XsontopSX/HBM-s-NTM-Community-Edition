package com.hbm.datagen;

import com.hbm.HbmMod;
import com.hbm.block.BlastFurnaceBlock;
import com.hbm.block.CoalGeneratorBlock;
import com.hbm.block.ElectricFurnaceBlock;
import com.hbm.block.FluidDuctBlock;
import com.hbm.block.RedCableBlock;
import com.hbm.registry.ModBlocks;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.MultiPartBlockStateBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class HbmBlockStateProvider extends BlockStateProvider {
    public HbmBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, HbmMod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        // Core & Storage
        simpleCube(ModBlocks.URANIUM_BLOCK.get(), "uranium_block");
        simpleCube(ModBlocks.STEEL_BLOCK.get(), "steel_block");
        simpleCube(ModBlocks.TITANIUM_BLOCK.get(), "titanium_block");
        simpleCube(ModBlocks.LEAD_BLOCK.get(), "lead_block");
        simpleCube(ModBlocks.RED_COPPER_BLOCK.get(), "red_copper_block");

        // Ores
        simpleCube(ModBlocks.ORE_URANIUM.get(), "ore_uranium");
        simpleCube(ModBlocks.ORE_TITANIUM.get(), "ore_titanium");
        simpleCube(ModBlocks.ORE_LEAD.get(), "ore_lead");
        simpleCube(ModBlocks.ORE_THORIUM.get(), "ore_thorium");
        simpleCube(ModBlocks.ORE_TUNGSTEN.get(), "ore_tungsten");
        simpleCube(ModBlocks.ORE_SULFUR.get(), "ore_sulfur");
        simpleCube(ModBlocks.ORE_NITER.get(), "ore_niter");
        simpleCube(ModBlocks.ORE_FLUORITE.get(), "ore_fluorite");

        // Energy Battery
        ModelFile batteryModel = models().cube(
                "energy_battery",
                modLoc("block/energy_battery_top"),
                modLoc("block/energy_battery_top"),
                modLoc("block/energy_battery_front"),
                modLoc("block/energy_battery_side"),
                modLoc("block/energy_battery_side"),
                modLoc("block/energy_battery_side")
        ).texture("particle", modLoc("block/energy_battery_side"));
        simpleBlockWithItem(ModBlocks.ENERGY_BATTERY.get(), batteryModel);

        // Dummy
        simpleBlock(ModBlocks.DUMMY_BLOCK.get(), models().getBuilder("dummy_block"));

        // Transport Networks (Multipart)
        pipeBlock(ModBlocks.RED_CABLE.get(), "red_cable",
                RedCableBlock.NORTH, RedCableBlock.SOUTH, RedCableBlock.EAST,
                RedCableBlock.WEST, RedCableBlock.UP, RedCableBlock.DOWN);
        pipeBlock(ModBlocks.FLUID_DUCT.get(), "fluid_duct",
                FluidDuctBlock.NORTH, FluidDuctBlock.SOUTH, FluidDuctBlock.EAST,
                FluidDuctBlock.WEST, FluidDuctBlock.UP, FluidDuctBlock.DOWN);

        // Blast Furnace
        ModelFile blastOff = models().orientableWithBottom(
                "blast_furnace_off",
                modLoc("block/blast_furnace_side"),
                modLoc("block/blast_furnace_front_off"),
                modLoc("block/blast_furnace_side"),
                modLoc("block/blast_furnace_top_off")
        );
        ModelFile blastOn = models().orientableWithBottom(
                "blast_furnace_on",
                modLoc("block/blast_furnace_side"),
                modLoc("block/blast_furnace_front_on"),
                modLoc("block/blast_furnace_side"),
                modLoc("block/blast_furnace_top_on")
        );
        horizontalBlock(ModBlocks.BLAST_FURNACE.get(), state -> state.getValue(BlastFurnaceBlock.LIT) ? blastOn : blastOff);
        simpleBlockItem(ModBlocks.BLAST_FURNACE.get(), blastOff);

        // Coal Generator
        ModelFile coalOff = models().orientableWithBottom(
                "coal_generator_off",
                modLoc("block/coal_generator_side"),
                modLoc("block/coal_generator_front_off"),
                modLoc("block/coal_generator_bottom"),
                modLoc("block/coal_generator_top")
        );
        ModelFile coalOn = models().orientableWithBottom(
                "coal_generator_on",
                modLoc("block/coal_generator_side"),
                modLoc("block/coal_generator_front_on"),
                modLoc("block/coal_generator_bottom"),
                modLoc("block/coal_generator_top")
        );
        horizontalBlock(ModBlocks.COAL_GENERATOR.get(), state -> state.getValue(CoalGeneratorBlock.LIT) ? coalOn : coalOff);
        simpleBlockItem(ModBlocks.COAL_GENERATOR.get(), coalOff);

        // Electric Furnace
        ModelFile elecOff = models().orientableWithBottom(
                "electric_furnace_off",
                modLoc("block/electric_furnace_side"),
                modLoc("block/electric_furnace_front_off"),
                modLoc("block/electric_furnace_bottom"),
                modLoc("block/electric_furnace_top")
        );
        ModelFile elecOn = models().orientableWithBottom(
                "electric_furnace_on",
                modLoc("block/electric_furnace_side"),
                modLoc("block/electric_furnace_front_on"),
                modLoc("block/electric_furnace_bottom"),
                modLoc("block/electric_furnace_top")
        );
        horizontalBlock(ModBlocks.ELECTRIC_FURNACE.get(), state -> state.getValue(ElectricFurnaceBlock.LIT) ? elecOn : elecOff);
        simpleBlockItem(ModBlocks.ELECTRIC_FURNACE.get(), elecOff);

        // Shredder
        ModelFile shredderModel = models().orientableWithBottom(
                "shredder",
                modLoc("block/shredder_side"),
                modLoc("block/shredder_front"),
                modLoc("block/shredder_bottom"),
                modLoc("block/shredder_top")
        );
        horizontalBlock(ModBlocks.SHREDDER.get(), shredderModel);
        simpleBlockItem(ModBlocks.SHREDDER.get(), shredderModel);

        // Phase 3: RBMK Columns (cubeColumn with side & top/bottom)
        rbmkColumn(ModBlocks.RBMK_FUEL_ROD.get(), "rbmk_fuel_rod");
        rbmkColumn(ModBlocks.RBMK_CONTROL_ROD.get(), "rbmk_control_rod");
        rbmkColumn(ModBlocks.RBMK_BOILER.get(), "rbmk_boiler");
        rbmkColumn(ModBlocks.RBMK_MODERATOR.get(), "rbmk_moderator");
        rbmkColumn(ModBlocks.RBMK_REFLECTOR.get(), "rbmk_reflector");
        rbmkColumn(ModBlocks.RBMK_BLANK.get(), "rbmk_blank");

        // Steam Turbine
        ModelFile turbineModel = models().cubeBottomTop(
                "steam_turbine",
                modLoc("block/steam_turbine_side"),
                modLoc("block/steam_turbine_side"),
                modLoc("block/steam_turbine_top")
        );
        horizontalBlock(ModBlocks.STEAM_TURBINE.get(), turbineModel);
        simpleBlockItem(ModBlocks.STEAM_TURBINE.get(), turbineModel);

        // Phase 4: Fallout, Nuclear Bombs & Launch Pad
        simpleCube(ModBlocks.WASTE_TRINITITE.get(), "waste_trinitite");
        simpleCube(ModBlocks.WASTE_BLOCK.get(), "waste_block");
        simpleBlockWithItem(ModBlocks.WASTE_GRASS.get(), models().cubeBottomTop(
                "waste_grass",
                modLoc("block/waste_grass_side"),
                modLoc("block/waste_earth_bottom"),
                modLoc("block/waste_grass_top")
        ));

        simpleBlockWithItem(ModBlocks.NUKE_CHARGE.get(), models().cubeBottomTop(
                "nuke_charge",
                modLoc("block/nuke_charge_side"),
                modLoc("block/nuke_charge_top"),
                modLoc("block/nuke_charge_top")
        ));
        simpleCube(ModBlocks.NUKE_N2.get(), "nuke_n2");
        simpleCube(ModBlocks.NUKE_FATMAN.get(), "nuke_fatman");
        simpleCube(ModBlocks.NUKE_TSAR.get(), "nuke_tsar");

        simpleBlockWithItem(ModBlocks.LAUNCH_PAD.get(), models().cubeBottomTop(
                "launch_pad",
                modLoc("block/launch_pad_side"),
                modLoc("block/launch_pad_side"),
                modLoc("block/launch_pad_top")
        ));
    }

    private void rbmkColumn(Block block, String name) {
        ModelFile model = models().cubeColumn(name, modLoc("block/" + name + "_side"), modLoc("block/" + name + "_top"));
        simpleBlockWithItem(block, model);
    }

    private void simpleCube(Block block, String name) {
        simpleBlockWithItem(block, models().cubeAll(name, modLoc("block/" + name)));
    }

    private void pipeBlock(Block block, String name,
                           BooleanProperty north, BooleanProperty south, BooleanProperty east,
                           BooleanProperty west, BooleanProperty up, BooleanProperty down) {
        ModelFile core = models().withExistingParent(name + "_core", mcLoc("block/block"))
                .texture("tex", modLoc("block/" + name))
                .texture("particle", modLoc("block/" + name))
                .element()
                .from(5, 5, 5).to(11, 11, 11)
                .allFaces((dir, face) -> face.uvs(5, 5, 11, 11).texture("#tex"))
                .end();

        ModelFile arm = models().withExistingParent(name + "_arm", mcLoc("block/block"))
                .texture("tex", modLoc("block/" + name))
                .texture("particle", modLoc("block/" + name))
                .element()
                .from(5, 5, 0).to(11, 11, 5)
                .allFaces((dir, face) -> face.uvs(5, 0, 11, 5).texture("#tex"))
                .end();

        MultiPartBlockStateBuilder builder = getMultipartBuilder(block);
        builder.part().modelFile(core).addModel().end();
        builder.part().modelFile(arm).addModel().condition(north, true).end();
        builder.part().modelFile(arm).rotationY(180).addModel().condition(south, true).end();
        builder.part().modelFile(arm).rotationY(90).addModel().condition(east, true).end();
        builder.part().modelFile(arm).rotationY(270).addModel().condition(west, true).end();
        builder.part().modelFile(arm).rotationX(270).addModel().condition(up, true).end();
        builder.part().modelFile(arm).rotationX(90).addModel().condition(down, true).end();

        simpleBlockItem(block, core);
    }
}

package com.hbm.registry;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public final class ModCapabilities {
    private ModCapabilities() {
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        // Energy Storage
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ModBlockEntities.ENERGY_BATTERY_BE.get(),
                (be, side) -> be.getEnergyStorage().asForgeEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ModBlockEntities.RED_CABLE_BE.get(),
                (be, side) -> be.getEnergyStorage().asForgeEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ModBlockEntities.COAL_GENERATOR_BE.get(),
                (be, side) -> be.getEnergyStorage().asForgeEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ModBlockEntities.ELECTRIC_FURNACE_BE.get(),
                (be, side) -> be.getEnergyStorage().asForgeEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ModBlockEntities.SHREDDER_BE.get(),
                (be, side) -> be.getEnergyStorage().asForgeEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ModBlockEntities.STEAM_TURBINE_BE.get(),
                (be, side) -> be.getEnergyStorage().asForgeEnergy());
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ModBlockEntities.LAUNCH_PAD_BE.get(),
                (be, side) -> be.getEnergyStorage().asForgeEnergy());

        // Fluid Handler
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, ModBlockEntities.FLUID_DUCT_BE.get(),
                (be, side) -> be.getTank());
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, ModBlockEntities.RBMK_BOILER_BE.get(),
                (be, side) -> be.getFluidHandler());
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, ModBlockEntities.STEAM_TURBINE_BE.get(),
                (be, side) -> be.getSteamTank());

        // Item Handlers
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.BLAST_FURNACE_BE.get(),
                (be, side) -> be.getItems());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.COAL_GENERATOR_BE.get(),
                (be, side) -> be.getItems());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.ELECTRIC_FURNACE_BE.get(),
                (be, side) -> be.getItems());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.SHREDDER_BE.get(),
                (be, side) -> be.getItems());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.RBMK_FUEL_ROD_BE.get(),
                (be, side) -> be.getItems());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.LAUNCH_PAD_BE.get(),
                (be, side) -> be.getItems());
    }
}

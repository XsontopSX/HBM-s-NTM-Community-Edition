package com.hbm.recipe;

import com.hbm.registry.ModBlocks;
import com.hbm.registry.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Supplier;

public final class ShredderRecipes {
    public record ShredRecipe(Supplier<Item> input, Supplier<Item> output, int count) {
        public boolean matches(ItemStack stack) {
            return !stack.isEmpty() && stack.is(input.get());
        }

        public ItemStack createOutput() {
            return new ItemStack(output.get(), count);
        }
    }

    private static final List<ShredRecipe> RECIPES = List.of(
            // HBM ores -> 2x powder
            new ShredRecipe(() -> ModBlocks.ORE_URANIUM.get().asItem(), ModItems.URANIUM_POWDER, 2),
            new ShredRecipe(() -> ModBlocks.ORE_TITANIUM.get().asItem(), ModItems.TITANIUM_POWDER, 2),
            new ShredRecipe(() -> ModBlocks.ORE_LEAD.get().asItem(), ModItems.LEAD_POWDER, 2),
            // Vanilla ores & raw metals -> 2x powder
            new ShredRecipe(() -> Items.IRON_ORE, ModItems.IRON_POWDER, 2),
            new ShredRecipe(() -> Items.DEEPSLATE_IRON_ORE, ModItems.IRON_POWDER, 2),
            new ShredRecipe(() -> Items.RAW_IRON, ModItems.IRON_POWDER, 2),
            new ShredRecipe(() -> Items.GOLD_ORE, ModItems.GOLD_POWDER, 2),
            new ShredRecipe(() -> Items.DEEPSLATE_GOLD_ORE, ModItems.GOLD_POWDER, 2),
            new ShredRecipe(() -> Items.RAW_GOLD, ModItems.GOLD_POWDER, 2),
            new ShredRecipe(() -> Items.COPPER_ORE, ModItems.COPPER_POWDER, 2),
            new ShredRecipe(() -> Items.DEEPSLATE_COPPER_ORE, ModItems.COPPER_POWDER, 2),
            new ShredRecipe(() -> Items.RAW_COPPER, ModItems.COPPER_POWDER, 2),
            new ShredRecipe(() -> Items.COAL_ORE, ModItems.COAL_POWDER, 2),
            new ShredRecipe(() -> Items.DEEPSLATE_COAL_ORE, ModItems.COAL_POWDER, 2),
            new ShredRecipe(() -> Items.COAL, ModItems.COAL_POWDER, 1),
            // Ingots -> 1x powder
            new ShredRecipe(() -> Items.IRON_INGOT, ModItems.IRON_POWDER, 1),
            new ShredRecipe(() -> Items.GOLD_INGOT, ModItems.GOLD_POWDER, 1),
            new ShredRecipe(() -> Items.COPPER_INGOT, ModItems.COPPER_POWDER, 1),
            new ShredRecipe(ModItems.URANIUM_INGOT, ModItems.URANIUM_POWDER, 1),
            new ShredRecipe(ModItems.TITANIUM_INGOT, ModItems.TITANIUM_POWDER, 1),
            new ShredRecipe(ModItems.LEAD_INGOT, ModItems.LEAD_POWDER, 1)
    );

    private ShredderRecipes() {
    }

    @Nullable
    public static ShredRecipe find(ItemStack input) {
        for (ShredRecipe recipe : RECIPES) {
            if (recipe.matches(input)) {
                return recipe;
            }
        }
        return null;
    }

    public static List<ShredRecipe> getAll() {
        return RECIPES;
    }
}

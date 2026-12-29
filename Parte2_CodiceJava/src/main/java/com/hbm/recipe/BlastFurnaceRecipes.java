package com.hbm.recipe;

import com.hbm.registry.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Supplier;

public final class BlastFurnaceRecipes {
    public record BlastRecipe(Supplier<Item> inputA, Supplier<Item> inputB, Supplier<Item> output, int count, int ticks) {
        public boolean matches(ItemStack a, ItemStack b) {
            if (a.isEmpty() || b.isEmpty()) {
                return false;
            }
            Item ia = inputA.get();
            Item ib = inputB.get();
            return (a.is(ia) && b.is(ib)) || (a.is(ib) && b.is(ia));
        }

        public ItemStack createOutput() {
            return new ItemStack(output.get(), count);
        }
    }

    private static final List<BlastRecipe> RECIPES = List.of(
            new BlastRecipe(() -> Items.IRON_INGOT, () -> Items.COAL, ModItems.STEEL_INGOT, 1, 200),
            new BlastRecipe(() -> Items.IRON_INGOT, () -> Items.CHARCOAL, ModItems.STEEL_INGOT, 1, 200),
            new BlastRecipe(() -> Items.IRON_INGOT, ModItems.COAL_POWDER, ModItems.STEEL_INGOT, 1, 180),
            new BlastRecipe(() -> Items.COPPER_INGOT, () -> Items.REDSTONE, ModItems.RED_COPPER_INGOT, 1, 160),
            new BlastRecipe(ModItems.URANIUM_POWDER, () -> Items.COAL, ModItems.URANIUM_INGOT, 1, 200),
            new BlastRecipe(ModItems.LEAD_INGOT, () -> Items.COPPER_INGOT, ModItems.RED_COPPER_INGOT, 2, 200)
    );

    private BlastFurnaceRecipes() {
    }

    @Nullable
    public static BlastRecipe find(ItemStack inputA, ItemStack inputB) {
        for (BlastRecipe recipe : RECIPES) {
            if (recipe.matches(inputA, inputB)) {
                return recipe;
            }
        }
        return null;
    }

    public static List<BlastRecipe> getAll() {
        return RECIPES;
    }
}

package com.alpharip.staffmod.Prototypes.SearchableItems;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;

/** Extracts supported vanilla and Forge 1.8.9 recipes; unknown dynamic recipes are skipped. */
public final class SIRecipeExtractor {
    public SIRecipe extract(IRecipe source) {
        if (source == null || source.getRecipeOutput() == null) {
            return null;
        }

        List<SIRecipeIngredient> ingredients = new ArrayList<SIRecipeIngredient>();
        SIRecipeType type;
        int width = 3;
        int height = 3;

        if (source instanceof ShapedRecipes) {
            ShapedRecipes recipe = (ShapedRecipes) source;
            for (ItemStack stack : recipe.recipeItems) {
                ingredients.add(single(stack));
            }
            width = Math.max(1, recipe.recipeWidth);
            height = Math.max(1, recipe.recipeHeight);
            type = SIRecipeType.SHAPED;
        } else if (source instanceof ShapelessRecipes) {
            for (Object value : ((ShapelessRecipes) source).recipeItems) {
                ingredients.add(convert(value));
            }
            type = SIRecipeType.SHAPELESS;
        } else if (source instanceof ShapedOreRecipe) {
            Object[] input = ((ShapedOreRecipe) source).getInput();
            if (input != null) {
                for (Object value : input) {
                    ingredients.add(convert(value));
                }
            }
            type = SIRecipeType.ORE_DICTIONARY;
        } else if (source instanceof ShapelessOreRecipe) {
            for (Object value : ((ShapelessOreRecipe) source).getInput()) {
                ingredients.add(convert(value));
            }
            type = SIRecipeType.ORE_DICTIONARY;
        } else {
            return null;
        }

        if (ingredients.isEmpty()) {
            return null;
        }
        return new SIRecipe(source.getRecipeOutput(), ingredients, type, width, height);
    }

    /** Normalizes a vanilla furnace mapping into SI's common recipe model. */
    public SIRecipe extractSmelting(ItemStack input, ItemStack output) {
        if (input == null || output == null) {
            return null;
        }
        List<SIRecipeIngredient> ingredients = new ArrayList<SIRecipeIngredient>();
        ingredients.add(single(input));
        return new SIRecipe(output, ingredients, SIRecipeType.SMELTING, 1, 1);
    }

    private SIRecipeIngredient single(ItemStack stack) {
        List<ItemStack> alternatives = new ArrayList<ItemStack>();
        if (stack != null) {
            alternatives.add(stack.copy());
        }
        return new SIRecipeIngredient(alternatives);
    }

    private SIRecipeIngredient convert(Object value) {
        List<ItemStack> alternatives = new ArrayList<ItemStack>();
        add(alternatives, value);
        return new SIRecipeIngredient(alternatives);
    }

    private void add(List<ItemStack> alternatives, Object value) {
        if (value instanceof ItemStack) {
            alternatives.add(((ItemStack) value).copy());
        } else if (value instanceof Item) {
            alternatives.add(new ItemStack((Item) value));
        } else if (value instanceof Block) {
            alternatives.add(new ItemStack((Block) value));
        } else if (value instanceof String) {
            for (ItemStack stack : OreDictionary.getOres((String) value)) {
                if (stack != null) {
                    alternatives.add(stack.copy());
                }
            }
        } else if (value instanceof List) {
            for (Object nested : (List<?>) value) {
                add(alternatives, nested);
            }
        }
    }
}

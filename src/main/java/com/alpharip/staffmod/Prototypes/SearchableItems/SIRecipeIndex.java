package com.alpharip.staffmod.Prototypes.SearchableItems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.item.crafting.IRecipe;

/** Indexes supported crafting and furnace recipes by output and reverse ingredient use. */
public final class SIRecipeIndex {
    private final SIRecipeExtractor extractor = new SIRecipeExtractor();
    private final Map<String, List<SIRecipe>> outputs = new HashMap<String, List<SIRecipe>>();
    private final List<SIRecipe> all = new ArrayList<SIRecipe>();

    public void rebuild() {
        outputs.clear();
        all.clear();

        for (Object value : CraftingManager.getInstance().getRecipeList()) {
            if (value instanceof IRecipe) {
                try {
                    add(extractor.extract((IRecipe) value));
                } catch (RuntimeException ignored) {
                    // A broken third-party recipe must not stop the rest of the index from loading.
                }
            }
        }

        for (Map.Entry<ItemStack, ItemStack> entry
                : FurnaceRecipes.instance().getSmeltingList().entrySet()) {
            try {
                add(extractor.extractSmelting(entry.getKey(), entry.getValue()));
            } catch (RuntimeException ignored) {
                // Skip malformed furnace entries without losing the remaining recipes.
            }
        }
    }

    private void add(SIRecipe recipe) {
        if (recipe == null || recipe.getOutput() == null) {
            return;
        }
        all.add(recipe);
        String outputKey = key(recipe.getOutput());
        List<SIRecipe> recipes = outputs.get(outputKey);
        if (recipes == null) {
            recipes = new ArrayList<SIRecipe>();
            outputs.put(outputKey, recipes);
        }
        recipes.add(recipe);
    }

    public List<SIRecipe> getRecipesForOutput(ItemStack stack) {
        List<SIRecipe> recipes = outputs.get(key(stack));
        return recipes == null ? Collections.<SIRecipe>emptyList()
                : Collections.unmodifiableList(recipes);
    }

    public List<SIRecipe> getRecipesUsing(ItemStack stack) {
        List<SIRecipe> results = new ArrayList<SIRecipe>();
        if (stack == null) {
            return results;
        }
        for (SIRecipe recipe : all) {
            for (SIRecipeIngredient ingredient : recipe.getIngredients()) {
                if (ingredient.matches(stack)) {
                    results.add(recipe);
                    break;
                }
            }
        }
        return Collections.unmodifiableList(results);
    }

    private String key(ItemStack stack) {
        if (stack == null || stack.getItem() == null) {
            return "";
        }
        Object registryName = Item.itemRegistry.getNameForObject(stack.getItem());
        return (registryName == null ? "" : registryName.toString()) + "#" + stack.getItemDamage();
    }
}

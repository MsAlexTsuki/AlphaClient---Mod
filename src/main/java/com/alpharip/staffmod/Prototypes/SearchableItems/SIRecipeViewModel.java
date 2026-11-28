package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*; import net.minecraft.item.ItemStack;
/** Supplies the selected item's recipe and usage lists. */
public final class SIRecipeViewModel {
 private final SIRecipeIndex index; public SIRecipeViewModel(SIRecipeIndex i){index=i;}
 public List<SIRecipe> recipes(ItemStack s){return index==null?Collections.<SIRecipe>emptyList():index.getRecipesForOutput(s);}
 public List<SIRecipe> uses(ItemStack s){return index==null?Collections.<SIRecipe>emptyList():index.getRecipesUsing(s);}
}
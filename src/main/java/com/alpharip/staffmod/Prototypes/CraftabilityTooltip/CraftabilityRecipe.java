package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;import net.minecraft.item.ItemStack;import net.minecraft.item.crafting.IRecipe;
/** Immutable display snapshot of one supported registered recipe. */
public final class CraftabilityRecipe {
 private final IRecipe source;private final ItemStack output;private final List<CraftabilityIngredient> ingredients;
 public CraftabilityRecipe(IRecipe source,ItemStack output,List<CraftabilityIngredient> ingredients){
  if(source==null||output==null||output.getItem()==null)throw new IllegalArgumentException("Recipe and output are required");
  this.source=source;this.output=output.copy();this.ingredients=Collections.unmodifiableList(new ArrayList<CraftabilityIngredient>(ingredients));
 }
 public IRecipe getSource(){return source;} public ItemStack getOutput(){return output.copy();}
 public List<CraftabilityIngredient> getIngredients(){return ingredients;}
}
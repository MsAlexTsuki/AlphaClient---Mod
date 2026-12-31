package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;import net.minecraft.block.Block;import net.minecraft.item.*;import net.minecraft.item.crafting.*;
import net.minecraftforge.oredict.*;
/** Extracts vanilla and Forge 1.8.9 shaped/shapeless and OreDictionary recipe ingredients. */
public final class CraftabilityRecipeExtractor {
 public CraftabilityRecipe extract(IRecipe recipe){
  if(recipe==null)return null;ItemStack output;try{output=recipe.getRecipeOutput();}catch(RuntimeException e){return null;}
  if(output==null||output.getItem()==null)return null;List<CraftabilityIngredient> ingredients=new ArrayList<CraftabilityIngredient>();
  try{
   if(recipe instanceof ShapedRecipes){for(ItemStack s:((ShapedRecipes)recipe).recipeItems)if(s!=null)ingredients.add(single(s));}
   else if(recipe instanceof ShapelessRecipes){for(ItemStack s:((ShapelessRecipes)recipe).recipeItems)if(s!=null)ingredients.add(single(s));}
   else if(recipe instanceof ShapedOreRecipe){for(Object v:((ShapedOreRecipe)recipe).getInput())if(v!=null)ingredients.add(from(v));}
   else if(recipe instanceof ShapelessOreRecipe){for(Object v:((ShapelessOreRecipe)recipe).getInput())if(v!=null)ingredients.add(from(v));}
   else return null; // Dynamic and mod-specific recipes without stable public ingredients are skipped.
  }catch(RuntimeException e){return null;}
  if(ingredients.isEmpty())return null;for(CraftabilityIngredient i:ingredients)if(!i.isSupported())return null;
  return new CraftabilityRecipe(recipe,output,ingredients);
 }
 private CraftabilityIngredient single(ItemStack s){return new CraftabilityIngredient(Collections.singletonList(s));}
 private CraftabilityIngredient from(Object v){
  List<ItemStack> result=new ArrayList<ItemStack>();
  if(v instanceof ItemStack)result.add(((ItemStack)v).copy());
  else if(v instanceof Item)result.add(new ItemStack((Item)v));
  else if(v instanceof Block){Item i=Item.getItemFromBlock((Block)v);if(i!=null)result.add(new ItemStack(i));}
  else if(v instanceof String)add(result,OreDictionary.getOres((String)v));
  else if(v instanceof List<?>)for(Object o:(List<?>)v){
   if(o instanceof ItemStack)result.add(((ItemStack)o).copy());
   else if(o instanceof Item)result.add(new ItemStack((Item)o));
   else if(o instanceof Block){Item i=Item.getItemFromBlock((Block)o);if(i!=null)result.add(new ItemStack(i));}
  }
  return new CraftabilityIngredient(result);
 }
 private void add(List<ItemStack> to,List<ItemStack> from){if(from!=null)for(ItemStack s:from)if(s!=null&&s.getItem()!=null)to.add(s.copy());}
}
package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*; import net.minecraft.block.Block; import net.minecraft.item.*; import net.minecraft.item.crafting.*; import net.minecraftforge.oredict.*;
/** Extracts supported vanilla and Forge 1.8.9 recipe ingredients. Unknown dynamic recipes are skipped. */
public final class SIRecipeExtractor {
 public SIRecipe extract(IRecipe src){if(src==null||src.getRecipeOutput()==null)return null;List<SIRecipeIngredient> in=new ArrayList<SIRecipeIngredient>();SIRecipeType type;int w=3,h=3;
  if(src instanceof ShapedRecipes){ShapedRecipes r=(ShapedRecipes)src;for(ItemStack s:r.recipeItems)in.add(one(s));w=Math.max(1,r.recipeWidth);h=Math.max(1,r.recipeHeight);type=SIRecipeType.SHAPED;}
  else if(src instanceof ShapelessRecipes){for(Object v:((ShapelessRecipes)src).recipeItems)in.add(convert(v));type=SIRecipeType.SHAPELESS;}
  else if(src instanceof ShapedOreRecipe){Object[] a=((ShapedOreRecipe)src).getInput();if(a!=null)for(Object v:a)in.add(convert(v));type=SIRecipeType.ORE_DICTIONARY;}
  else if(src instanceof ShapelessOreRecipe){for(Object v:((ShapelessOreRecipe)src).getInput())in.add(convert(v));type=SIRecipeType.ORE_DICTIONARY;}
  else return null;return new SIRecipe(src.getRecipeOutput(),in,type,w,h);}
 private SIRecipeIngredient one(ItemStack s){List<ItemStack> a=new ArrayList<ItemStack>();if(s!=null)a.add(s.copy());return new SIRecipeIngredient(a);}
 private SIRecipeIngredient convert(Object v){List<ItemStack>a=new ArrayList<ItemStack>();add(a,v);return new SIRecipeIngredient(a);}
 private void add(List<ItemStack>a,Object v){if(v instanceof ItemStack)a.add(((ItemStack)v).copy());else if(v instanceof Item)a.add(new ItemStack((Item)v));else if(v instanceof Block)a.add(new ItemStack((Block)v));else if(v instanceof String){for(ItemStack s:OreDictionary.getOres((String)v))if(s!=null)a.add(s.copy());}else if(v instanceof List)for(Object x:(List<?>)v)add(a,x);}
}
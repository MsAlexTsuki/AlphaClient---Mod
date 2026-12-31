package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;import net.minecraft.item.ItemStack;import net.minecraft.item.crafting.*;
/** Cached index of supported crafting recipes. */
public final class CraftabilityRecipeCatalog {
 private final CraftabilityRecipeExtractor extractor=new CraftabilityRecipeExtractor();
 private final List<CraftabilityRecipe> recipes=new ArrayList<CraftabilityRecipe>();
 public synchronized void refresh(){recipes.clear();for(IRecipe source:CraftingManager.getInstance().getRecipeList())try{
  CraftabilityRecipe r=extractor.extract(source);if(r!=null)recipes.add(r);
 }catch(RuntimeException ignored){}}
 public synchronized List<CraftabilityRecipe> findRecipes(ItemStack output,int limit){
  if(output==null||output.getItem()==null)return Collections.emptyList();int max=Math.max(1,Math.min(5,limit));
  List<CraftabilityRecipe> found=new ArrayList<CraftabilityRecipe>();
  for(CraftabilityRecipe r:recipes)if(ItemStack.areItemsEqual(output,r.getOutput())){found.add(r);if(found.size()>=max)break;}
  return Collections.unmodifiableList(found);
 }
 public synchronized int size(){return recipes.size();}
}
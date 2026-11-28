package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;import net.minecraft.item.ItemStack;import net.minecraftforge.oredict.OreDictionary;
/** Allocates available stacks to recipe slots, checking the most restrictive alternatives first. */
public final class CraftabilityCalculator {
 public CraftabilityResult evaluate(CraftabilityRecipe recipe,List<ItemStack> inventory){
  if(recipe==null)return new CraftabilityResult(Collections.<CraftabilityIngredientStatus>emptyList(),0);
  final List<CraftabilityIngredient> ingredients=recipe.getIngredients();List<Integer> order=new ArrayList<Integer>();
  for(int i=0;i<ingredients.size();i++)order.add(i);
  Collections.sort(order,new Comparator<Integer>(){public int compare(Integer a,Integer b){
   return Integer.compare(ingredients.get(a).getAlternativeCount(),ingredients.get(b).getAlternativeCount());}});
  List<ItemStack> remaining=new ArrayList<ItemStack>();if(inventory!=null)for(ItemStack s:inventory)
   if(s!=null&&s.getItem()!=null&&s.stackSize>0)remaining.add(s.copy());
  boolean[] ok=new boolean[ingredients.size()];
  for(Integer index:order)ok[index]=consume(ingredients.get(index),remaining);
  List<CraftabilityIngredientStatus> statuses=new ArrayList<CraftabilityIngredientStatus>();int count=0;
  for(int i=0;i<ingredients.size();i++){statuses.add(new CraftabilityIngredientStatus(ingredients.get(i).getDisplayStack(),ok[i],1));if(ok[i])count++;}
  return new CraftabilityResult(statuses,count);
 }
 private boolean consume(CraftabilityIngredient ingredient,List<ItemStack> remaining){
  for(ItemStack candidate:ingredient.getCandidates())for(ItemStack stack:remaining)
   if(stack.stackSize>0&&OreDictionary.itemMatches(candidate,stack,false)){stack.stackSize--;return true;}
  return false;
 }
}
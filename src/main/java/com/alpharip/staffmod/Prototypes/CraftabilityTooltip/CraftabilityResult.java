package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;
/** Immutable inventory check result for one recipe. */
public final class CraftabilityResult {
 private final List<CraftabilityIngredientStatus> ingredients;private final int satisfiedCount;
 public CraftabilityResult(List<CraftabilityIngredientStatus> list,int count){
  ingredients=Collections.unmodifiableList(new ArrayList<CraftabilityIngredientStatus>(list));
  satisfiedCount=Math.max(0,Math.min(list.size(),count));
 }
 public List<CraftabilityIngredientStatus> getIngredients(){return ingredients;}
 public int getSatisfiedCount(){return satisfiedCount;}public int getTotalCount(){return ingredients.size();}
 public int getMissingCount(){return Math.max(0,ingredients.size()-satisfiedCount);}
 public boolean canCraft(){return !ingredients.isEmpty()&&satisfiedCount==ingredients.size();}
}
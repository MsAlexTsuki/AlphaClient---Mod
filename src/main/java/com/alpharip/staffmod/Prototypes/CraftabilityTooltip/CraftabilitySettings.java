package com.alpharip.staffmod.craftabilitytooltip;
/** Local settings for the tooltip. */
public final class CraftabilitySettings {
 private boolean enabled=true, showMissingIngredients=true, includeInventoryAndNearbyStorage=false;
 private int maximumRecipes=2;
 public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
 public boolean isShowMissingIngredients(){return showMissingIngredients;} public void setShowMissingIngredients(boolean v){showMissingIngredients=v;}
 public boolean isIncludeInventoryAndNearbyStorage(){return includeInventoryAndNearbyStorage;}
 public void setIncludeInventoryAndNearbyStorage(boolean v){includeInventoryAndNearbyStorage=v;}
 public int getMaximumRecipes(){return maximumRecipes;} public void setMaximumRecipes(int v){maximumRecipes=Math.max(1,Math.min(5,v));}
}
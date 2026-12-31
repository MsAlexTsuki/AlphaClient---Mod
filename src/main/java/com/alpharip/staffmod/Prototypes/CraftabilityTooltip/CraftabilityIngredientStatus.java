package com.alpharip.staffmod.craftabilitytooltip;
import net.minecraft.item.ItemStack;
/** Inventory result for one ingredient slot. */
public final class CraftabilityIngredientStatus {
 private final ItemStack displayStack;private final boolean satisfied;private final int requiredCount;
 public CraftabilityIngredientStatus(ItemStack stack,boolean satisfied,int required){
  displayStack=stack==null?null:stack.copy();this.satisfied=satisfied;requiredCount=Math.max(1,required);
 }
 public ItemStack getDisplayStack(){return displayStack==null?null:displayStack.copy();}
 public boolean isSatisfied(){return satisfied;}public int getRequiredCount(){return requiredCount;}
}
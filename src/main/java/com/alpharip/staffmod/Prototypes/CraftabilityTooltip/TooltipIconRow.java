package com.alpharip.staffmod.craftabilitytooltip;
import net.minecraft.item.ItemStack;
/** Item icon and the zero-based line index where it belongs. */
public final class TooltipIconRow {
 private final int lineIndex;private final ItemStack stack;
 public TooltipIconRow(int index,ItemStack value){lineIndex=index;stack=value==null?null:value.copy();}
 public int getLineIndex(){return lineIndex;}public ItemStack getStack(){return stack==null?null:stack.copy();}
}
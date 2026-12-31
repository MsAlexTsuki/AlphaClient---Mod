package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;import net.minecraft.item.ItemStack;
/** One required recipe slot; candidate stacks are interchangeable alternatives. */
public final class CraftabilityIngredient {
 private final List<ItemStack> candidates;
 public CraftabilityIngredient(List<ItemStack> input){List<ItemStack> c=new ArrayList<ItemStack>();if(input!=null)for(ItemStack s:input)if(s!=null&&s.getItem()!=null)c.add(s.copy());candidates=Collections.unmodifiableList(c);}
 public List<ItemStack> getCandidates(){List<ItemStack> c=new ArrayList<ItemStack>();for(ItemStack s:candidates)c.add(s.copy());return Collections.unmodifiableList(c);}
 public ItemStack getDisplayStack(){return candidates.isEmpty()?null:candidates.get(0).copy();}
 public int getAlternativeCount(){return candidates.size();} public boolean isSupported(){return !candidates.isEmpty();}
}
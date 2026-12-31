package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*; import net.minecraft.item.ItemStack;
/** A crafting slot with one or more acceptable item variants. */
public final class SIRecipeIngredient {
 private final List<ItemStack> alternatives=new ArrayList<ItemStack>();
 public SIRecipeIngredient(List<ItemStack> values){if(values!=null)for(ItemStack s:values)if(s!=null)alternatives.add(s.copy());}
 public List<ItemStack> getAlternatives(){List<ItemStack> r=new ArrayList<ItemStack>();for(ItemStack s:alternatives)r.add(s.copy());return Collections.unmodifiableList(r);}
 public boolean matches(ItemStack s){if(s==null)return false;for(ItemStack a:alternatives)if(a.getItem()==s.getItem()&&(a.getItemDamage()==32767||a.getItemDamage()==s.getItemDamage()))return true;return false;}
}
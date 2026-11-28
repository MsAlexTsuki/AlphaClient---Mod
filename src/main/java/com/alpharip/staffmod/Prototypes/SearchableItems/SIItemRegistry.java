package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*; import net.minecraft.creativetab.CreativeTabs; import net.minecraft.item.*; import net.minecraft.util.ResourceLocation;
/** Reads registered items and creative variants without changing game state. */
public final class SIItemRegistry {
 private final List<SIItemEntry> entries=new ArrayList<SIItemEntry>();
 public void rebuild(){entries.clear(); Set<String> seen=new HashSet<String>(); for(Object raw:Item.itemRegistry.getKeys()){if(!(raw instanceof ResourceLocation))continue; ResourceLocation id=(ResourceLocation)raw; Item item=(Item)Item.itemRegistry.getObject(id); if(item==null)continue; CreativeTabs tab=item.getCreativeTab(); List<ItemStack> variants=new ArrayList<ItemStack>(); if(tab!=null)item.getSubItems(item,tab,variants); if(variants.isEmpty())variants.add(new ItemStack(item)); for(ItemStack s:variants){if(s==null||s.getItem()==null)continue; String key=id+"#"+s.getItemDamage()+"#"+s.getDisplayName(); if(seen.add(key))entries.add(new SIItemEntry(s,id.toString(),s.getDisplayName(),tab==null?"Other":tab.getTabLabel()));}} Collections.sort(entries,(a,b)->a.getName().compareToIgnoreCase(b.getName()));}
 public List<SIItemEntry> getItems(){return Collections.unmodifiableList(entries);}
}
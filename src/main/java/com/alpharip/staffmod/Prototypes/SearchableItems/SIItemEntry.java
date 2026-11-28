package com.alpharip.staffmod.Prototypes.SearchableItems;
import net.minecraft.item.ItemStack;
/** A searchable item variant and its display metadata. */
public final class SIItemEntry {
 private final ItemStack stack; private final String id,name,category;
 public SIItemEntry(ItemStack s,String id,String name,String category){stack=s==null?null:s.copy();this.id=id==null?"":id;this.name=name==null?"":name;this.category=category==null?"Other":category;}
 public ItemStack getStack(){return stack==null?null:stack.copy();} public String getId(){return id;} public String getName(){return name;} public String getCategory(){return category;}
}
package com.alpharip.staffmod.craftabilitytooltip;
import net.minecraft.item.Item;import net.minecraft.item.ItemStack;import net.minecraft.util.ResourceLocation;
/** Key shared by ItemTooltipEvent and RenderTooltipEvent for the same hovered stack. */
public final class CraftabilityTooltipKey {
 private CraftabilityTooltipKey(){}
 public static String of(ItemStack stack){
  if(stack==null||stack.getItem()==null)return "";Object value=Item.itemRegistry.getNameForObject(stack.getItem());
  String name=value instanceof ResourceLocation?value.toString():String.valueOf(value);
  String tag=stack.getTagCompound()==null?"":stack.getTagCompound().toString();
  return name+"#"+stack.getMetadata()+"#"+tag+"#"+stack.getDisplayName();
 }
}
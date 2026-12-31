package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;import net.minecraft.entity.player.EntityPlayer;import net.minecraft.inventory.*;import net.minecraft.item.ItemStack;
/** Reads player inventory and optionally non-player slots in the currently open container. */
public final class CraftabilityInventoryScanner {
 public List<ItemStack> scan(EntityPlayer player,boolean includeOpenContainerStorage){
  List<ItemStack> stacks=new ArrayList<ItemStack>();if(player==null||player.inventory==null)return stacks;
  ItemStack[] main=player.inventory.mainInventory;if(main!=null)for(ItemStack s:main)add(stacks,s);
  if(includeOpenContainerStorage&&player.openContainer!=null&&player.openContainer.inventorySlots!=null)
   for(Object value:player.openContainer.inventorySlots)if(value instanceof Slot){
    Slot slot=(Slot)value;if(slot.inventory==player.inventory||slot.inventory instanceof InventoryCrafting)continue;
    if(slot.getHasStack())add(stacks,slot.getStack());
   }
  return stacks;
 }
 private void add(List<ItemStack> to,ItemStack s){if(s!=null&&s.getItem()!=null&&s.stackSize>0)to.add(s.copy());}
}
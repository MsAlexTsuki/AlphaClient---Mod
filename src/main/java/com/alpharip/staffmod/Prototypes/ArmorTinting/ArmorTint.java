package com.alpharip.staffmod.armortinting;
public final class ArmorTint {
 private final ArmorSlot slot;private final ArmorColor color;private final boolean enabled;
 public ArmorTint(ArmorSlot s,ArmorColor c,boolean e){if(s==null||c==null)throw new IllegalArgumentException("Slot and color are required.");slot=s;color=c;enabled=e;}
 public ArmorSlot getSlot(){return slot;}public ArmorColor getColor(){return color;}public boolean isEnabled(){return enabled;}
 public ArmorTint withColor(ArmorColor c){return new ArmorTint(slot,c,enabled);}public ArmorTint withEnabled(boolean e){return new ArmorTint(slot,color,e);}
}
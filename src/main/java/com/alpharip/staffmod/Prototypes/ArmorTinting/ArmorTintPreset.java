package com.alpharip.staffmod.armortinting;
public final class ArmorTintPreset {
 private final String id,name;private final ArmorColor color;
 public ArmorTintPreset(String i,String n,ArmorColor c){if(i==null||i.trim().isEmpty()||n==null||n.trim().isEmpty()||c==null)throw new IllegalArgumentException("Preset fields are required.");id=i.trim();name=n.trim();color=c;}
 public String getId(){return id;}public String getName(){return name;}public ArmorColor getColor(){return color;}
}
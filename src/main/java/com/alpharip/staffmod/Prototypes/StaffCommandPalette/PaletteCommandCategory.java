package com.alpharip.staffmod.StaffCommandPalette;
public enum PaletteCommandCategory { MODERATION("Moderation"),PLAYERS("Players"),INVESTIGATIONS("Investigations"),SERVER("Server"),UTILITY("Utility"),CUSTOM("Custom");
 private final String label;PaletteCommandCategory(String l){label=l;}public String getLabel(){return label;}
 public PaletteCommandCategory next(){PaletteCommandCategory[] v=values();return v[(ordinal()+1)%v.length];}
}
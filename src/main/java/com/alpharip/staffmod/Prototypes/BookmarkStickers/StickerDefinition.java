package com.alpharip.staffmod.prototypes.bookmarkstickers;

public final class StickerDefinition {
 private final String id,name,description,assetKey;
 private final StickerRarity rarity;
 private final StickerCategory category;
 private final boolean enabled;
 public StickerDefinition(String id,String name,String description,String assetKey,StickerRarity rarity,StickerCategory category,boolean enabled){
  this.id=required(id,"id");this.name=required(name,"name");this.description=description==null?"":description.trim();
  this.assetKey=required(assetKey,"assetKey");if(rarity==null||category==null)throw new IllegalArgumentException("rarity and category required");
  this.rarity=rarity;this.category=category;this.enabled=enabled;
 }
 private static String required(String s,String n){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException(n+" required");return s.trim();}
 public String getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
 public String getAssetKey(){return assetKey;} public StickerRarity getRarity(){return rarity;}
 public StickerCategory getCategory(){return category;} public boolean isEnabled(){return enabled;}
}
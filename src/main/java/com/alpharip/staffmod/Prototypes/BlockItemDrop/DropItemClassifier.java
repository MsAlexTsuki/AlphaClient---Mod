package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropItemClassifier {
    public DropItemCategory classify(String id) {
        if(id==null)return DropItemCategory.OTHER;
        if(id.contains("sword")||id.contains("bow"))return DropItemCategory.WEAPON;
        if(id.contains("pickaxe")||id.contains("axe")||id.contains("shovel"))return DropItemCategory.TOOL;
        if(id.contains("helmet")||id.contains("chestplate")||id.contains("leggings")||id.contains("boots"))return DropItemCategory.ARMOR;
        if(id.contains("food")||id.contains("apple")||id.contains("bread"))return DropItemCategory.FOOD;
        if(id.contains("potion"))return DropItemCategory.POTION;
        if(id.contains("ore")||id.contains("ingot")||id.contains("gem"))return DropItemCategory.RESOURCE;
        if(id.contains("stone")||id.contains("dirt")||id.contains("planks"))return DropItemCategory.BLOCK;
        return DropItemCategory.ITEM;
    }
}

package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseItem {
    private final String id, name;
    private final UseItemCategory category;
    private final int amount, metadata, durability;
    private final boolean damaged, effect;
    public UseItem(String i, String n, UseItemCategory c, int a, int m, int d, boolean x, boolean e) {
        if(i==null||i.trim().isEmpty())throw new IllegalArgumentException("item id");
        id=i;
        name=n==null?i:n;
        category=c==null?UseItemCategory.OTHER:c;
        amount=a;
        metadata=m;
        durability=d;
        damaged=x;
        effect=e;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public UseItemCategory getCategory() {
        return category;
    }
    public int getAmount() {
        return amount;
    }
    public int getMetadata() {
        return metadata;
    }
    public int getDurability() {
        return durability;
    }
    public boolean isDamaged() {
        return damaged;
    }
    public boolean hasEffect() {
        return effect;
    }
}

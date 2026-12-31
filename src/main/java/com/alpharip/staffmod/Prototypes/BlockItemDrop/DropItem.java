package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropItem {
    private final String itemId, displayName;
    private final DropItemCategory category;
    private final int amount, metadata;
    public DropItem(String id, String name, DropItemCategory c, int amount, int meta) {
        if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("item id");
        itemId=id;
        displayName=name==null?id:name;
        category=c==null?DropItemCategory.OTHER:c;
        this.amount=amount;
        metadata=meta;
    }
    public String getItemId() {
        return itemId;
    }
    public String getDisplayName() {
        return displayName;
    }
    public DropItemCategory getCategory() {
        return category;
    }
    public int getAmount() {
        return amount;
    }
    public int getMetadata() {
        return metadata;
    }
}

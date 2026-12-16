package com.alpharip.alphaclientrpg.inventory;

/** A single inventory slot's item stack. Stack limits are intentionally not defined yet. */
public final class AlphaRPGItemStack {
    private final String itemId;
    private final String displayName;
    private final int amount;

    public AlphaRPGItemStack(String itemId, String displayName, int amount) {
        if (itemId == null || itemId.trim().isEmpty()) {
            throw new IllegalArgumentException("Item ID cannot be empty.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Item amount must be positive.");
        }
        this.itemId = itemId;
        this.displayName = displayName == null || displayName.trim().isEmpty()
                ? itemId : displayName;
        this.amount = amount;
    }

    public String getItemId() { return itemId; }
    public String getDisplayName() { return displayName; }
    public int getAmount() { return amount; }

    public AlphaRPGItemStack withAmount(int newAmount) {
        return newAmount <= 0 ? null : new AlphaRPGItemStack(itemId, displayName, newAmount);
    }
}

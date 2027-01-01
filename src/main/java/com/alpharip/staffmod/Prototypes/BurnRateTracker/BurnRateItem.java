package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Resource categories tracked by the KitMap/HCF module. */
public enum BurnRateItem {
    GAP("Golden apples"), POTION("Potions"), PEARL("Ender pearls");
    private final String displayName;
    BurnRateItem(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}

package com.alpharip.staffmod.staffops.ideas;

/** Analysis limits only; these values do not restrict the original collector. */
public final class InventoryInteractionSettings {
    private final int maximumActions;
    public InventoryInteractionSettings(int maximumActions) { this.maximumActions = maximumActions; }
    public static InventoryInteractionSettings defaults() { return new InventoryInteractionSettings(10000); }
    public int getMaximumActions() { return maximumActions; }
}

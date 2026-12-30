package com.alpharip.staffmod.staffops.ideas;

/** Configures analysis only; it does not cap the original collector. */
public final class MovementConsistencySettings {
    private final int maximumValues;
    public MovementConsistencySettings() { this(10000); }
    public MovementConsistencySettings(int maximumValues) { this.maximumValues = maximumValues; }
    public int getMaximumValues() { return maximumValues; }
}

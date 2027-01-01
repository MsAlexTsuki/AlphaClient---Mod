package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Immutable local settings; no configuration file is written. */
public final class BurnRateSettings {
    private final boolean enabled, countKills;
    private final int maximumHistory;
    public BurnRateSettings(boolean enabled, boolean countKills, int maximumHistory) {
        if (maximumHistory < 1 || maximumHistory > 10000) throw new IllegalArgumentException("History capacity must be 1..10000");
        this.enabled=enabled; this.countKills=countKills; this.maximumHistory=maximumHistory;
    }
    public static BurnRateSettings defaults() { return new BurnRateSettings(true,true,100); }
    public boolean isEnabled() { return enabled; }
    public boolean isCountKills() { return countKills; }
    public int getMaximumHistory() { return maximumHistory; }
}

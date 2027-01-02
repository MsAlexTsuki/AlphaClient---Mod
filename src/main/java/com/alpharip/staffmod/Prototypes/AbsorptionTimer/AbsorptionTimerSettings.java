package com.alpharip.staffmod.absorptiontimer;

/** Immutable configuration. All durations are expressed in milliseconds. */
public final class AbsorptionTimerSettings {
    private final boolean enabled;
    private final long warningThresholdMillis;
    private final int maximumTrackedEffects;
    private final boolean retainExpired;
    private final int maximumHistoryEntries;

    public AbsorptionTimerSettings(boolean enabled, long warningThresholdMillis,
            int maximumTrackedEffects, boolean retainExpired, int maximumHistoryEntries) {
        this.enabled = enabled;
        this.warningThresholdMillis = warningThresholdMillis;
        this.maximumTrackedEffects = maximumTrackedEffects;
        this.retainExpired = retainExpired;
        this.maximumHistoryEntries = maximumHistoryEntries;
    }

    public static AbsorptionTimerSettings defaults() {
        return new AbsorptionTimerSettings(true, 5000L, 64, true, 500);
    }

    public boolean isEnabled() { return enabled; }
    public long getWarningThresholdMillis() { return warningThresholdMillis; }
    public int getMaximumTrackedEffects() { return maximumTrackedEffects; }
    public boolean isRetainExpired() { return retainExpired; }
    public int getMaximumHistoryEntries() { return maximumHistoryEntries; }
}
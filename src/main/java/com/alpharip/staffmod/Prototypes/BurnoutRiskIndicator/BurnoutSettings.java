package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Module settings. Defaults are conservative and do not imply medical thresholds. */
public final class BurnoutSettings {
    private final boolean enabled;
    private final RiskThresholds thresholds;
    private final int retentionDays;
    private final int minimumAggregateGroupSize;

    public BurnoutSettings(boolean enabled, RiskThresholds thresholds,
                           int retentionDays, int minimumAggregateGroupSize) {
        this.enabled = enabled;
        this.thresholds = thresholds;
        this.retentionDays = retentionDays;
        this.minimumAggregateGroupSize = minimumAggregateGroupSize;
    }

    public static BurnoutSettings defaults() {
        return new BurnoutSettings(true, RiskThresholds.defaults(), 90, 5);
    }

    public boolean isEnabled() { return enabled; }
    public RiskThresholds getThresholds() { return thresholds; }
    public int getRetentionDays() { return retentionDays; }
    public int getMinimumAggregateGroupSize() { return minimumAggregateGroupSize; }
}

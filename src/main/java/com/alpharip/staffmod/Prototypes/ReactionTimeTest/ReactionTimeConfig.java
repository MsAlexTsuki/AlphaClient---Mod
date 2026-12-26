package com.alpharip.staffmod.prototypes.reactiontimetest;

/** Immutable local settings for a reaction-time practice session. */
public final class ReactionTimeConfig {
    private final int trialCount;
    private final int minimumWaitMillis;
    private final int maximumWaitMillis;
    private final int maximumHistoryEntries;
    private final long lightningThresholdMillis;
    private final long fastThresholdMillis;
    private final long averageThresholdMillis;
    private final long slowThresholdMillis;

    public ReactionTimeConfig() {
        this(5, 1500, 4500, 30, 180L, 250L, 350L, 500L);
    }

    public ReactionTimeConfig(int trialCount, int minimumWaitMillis, int maximumWaitMillis,
                              int maximumHistoryEntries, long lightningThresholdMillis,
                              long fastThresholdMillis, long averageThresholdMillis,
                              long slowThresholdMillis) {
        if (trialCount < 1 || trialCount > 100) throw new IllegalArgumentException("trialCount must be 1..100");
        if (minimumWaitMillis < 250 || maximumWaitMillis < minimumWaitMillis || maximumWaitMillis > 30000)
            throw new IllegalArgumentException("Invalid random wait range");
        if (maximumHistoryEntries < 1 || maximumHistoryEntries > 1000)
            throw new IllegalArgumentException("maximumHistoryEntries must be 1..1000");
        if (lightningThresholdMillis < 0 || fastThresholdMillis < lightningThresholdMillis
                || averageThresholdMillis < fastThresholdMillis || slowThresholdMillis < averageThresholdMillis)
            throw new IllegalArgumentException("Reaction thresholds must be non-negative and ascending");
        this.trialCount = trialCount;
        this.minimumWaitMillis = minimumWaitMillis;
        this.maximumWaitMillis = maximumWaitMillis;
        this.maximumHistoryEntries = maximumHistoryEntries;
        this.lightningThresholdMillis = lightningThresholdMillis;
        this.fastThresholdMillis = fastThresholdMillis;
        this.averageThresholdMillis = averageThresholdMillis;
        this.slowThresholdMillis = slowThresholdMillis;
    }

    public int getTrialCount() { return trialCount; }
    public int getMinimumWaitMillis() { return minimumWaitMillis; }
    public int getMaximumWaitMillis() { return maximumWaitMillis; }
    public int getMaximumHistoryEntries() { return maximumHistoryEntries; }
    public long getLightningThresholdMillis() { return lightningThresholdMillis; }
    public long getFastThresholdMillis() { return fastThresholdMillis; }
    public long getAverageThresholdMillis() { return averageThresholdMillis; }
    public long getSlowThresholdMillis() { return slowThresholdMillis; }
}

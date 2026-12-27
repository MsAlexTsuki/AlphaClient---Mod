package com.alpharip.staffmod.prototypes.assisttracker;

public final class AssistConfig {
    private final long contributionWindowMillis;
    private final double minimumDamage;
    private final int maximumTrackedVictims;
    private final int maximumHistoryRecords;

    public AssistConfig() {
        this(10000L, 1.0D, 128, 100);
    }

    public AssistConfig(long contributionWindowMillis, double minimumDamage,
                        int maximumTrackedVictims, int maximumHistoryRecords) {
        this.contributionWindowMillis = contributionWindowMillis;
        this.minimumDamage = minimumDamage;
        this.maximumTrackedVictims = maximumTrackedVictims;
        this.maximumHistoryRecords = maximumHistoryRecords;
    }

    public long getContributionWindowMillis() { return contributionWindowMillis; }
    public double getMinimumDamage() { return minimumDamage; }
    public int getMaximumTrackedVictims() { return maximumTrackedVictims; }
    public int getMaximumHistoryRecords() { return maximumHistoryRecords; }
}

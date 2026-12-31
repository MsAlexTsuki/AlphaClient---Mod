package com.alpharip.staffmod.prototypes.bowaccuracytracker;

public final class BowAccuracyConfig {
    private final int maximumShotsPerSession;
    private final int historyLimit;

    public BowAccuracyConfig() { this(1000, 20); }

    public BowAccuracyConfig(int maximumShotsPerSession, int historyLimit) {
        this.maximumShotsPerSession = maximumShotsPerSession;
        this.historyLimit = historyLimit;
    }

    public int getMaximumShotsPerSession() { return maximumShotsPerSession; }
    public int getHistoryLimit() { return historyLimit; }
}
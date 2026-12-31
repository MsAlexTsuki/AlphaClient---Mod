package com.alpharip.staffmod.prototypes.bowaccuracytracker;

public final class BowAccuracyValidator {
    private BowAccuracyValidator() { }

    public static BowAccuracyConfig validate(BowAccuracyConfig config) {
        if (config == null) throw new IllegalArgumentException("config must not be null");
        if (config.getMaximumShotsPerSession() < 1 || config.getMaximumShotsPerSession() > 10000)
            throw new IllegalArgumentException("maximumShotsPerSession must be between 1 and 10000");
        if (config.getHistoryLimit() < 1 || config.getHistoryLimit() > 500)
            throw new IllegalArgumentException("historyLimit must be between 1 and 500");
        return config;
    }
}
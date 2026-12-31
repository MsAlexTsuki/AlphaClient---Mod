package com.alpharip.staffmod.prototypes.reactiontimetest;

/** Descriptive reaction-time bands; thresholds are configurable in ReactionTimeConfig. */
public enum ReactionTimeRating {
    LIGHTNING, FAST, AVERAGE, SLOW, VERY_SLOW, NO_RESULT;

    public static ReactionTimeRating fromMillis(long millis, ReactionTimeConfig config) {
        if (millis < 0L) return NO_RESULT;
        if (millis <= config.getLightningThresholdMillis()) return LIGHTNING;
        if (millis <= config.getFastThresholdMillis()) return FAST;
        if (millis <= config.getAverageThresholdMillis()) return AVERAGE;
        if (millis <= config.getSlowThresholdMillis()) return SLOW;
        return VERY_SLOW;
    }
}

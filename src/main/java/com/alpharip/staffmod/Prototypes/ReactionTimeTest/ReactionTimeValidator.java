package com.alpharip.staffmod.prototypes.reactiontimetest;

/** Input validation helpers for settings and imported result values. */
public final class ReactionTimeValidator {
    private ReactionTimeValidator() { }
    public static int requireTrialCount(int value) {
        if (value < 1 || value > 100) throw new IllegalArgumentException("Trial count must be 1..100");
        return value;
    }
    public static int requireWaitMillis(int value) {
        if (value < 250 || value > 30000) throw new IllegalArgumentException("Wait must be 250..30000 ms");
        return value;
    }
    public static long requireReactionMillis(long value) {
        if (value < 0L || value > 60000L) throw new IllegalArgumentException("Reaction time is outside the accepted range");
        return value;
    }
}

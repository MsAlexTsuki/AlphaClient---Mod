package com.alpharip.staffmod.prototypes.reactiontimetest;

/** Immutable result for one attempt. A negative reaction time means no valid result. */
public final class ReactionTimeTrial {
    private final int number;
    private final long reactionMillis;
    private final boolean falseStart;
    private final long completedAtMillis;

    public ReactionTimeTrial(int number, long reactionMillis, boolean falseStart, long completedAtMillis) {
        if (number < 1) throw new IllegalArgumentException("number must be positive");
        if (!falseStart && reactionMillis < 0L) throw new IllegalArgumentException("Valid trials need a reaction time");
        this.number = number;
        this.reactionMillis = reactionMillis;
        this.falseStart = falseStart;
        this.completedAtMillis = completedAtMillis;
    }

    public int getNumber() { return number; }
    public long getReactionMillis() { return reactionMillis; }
    public boolean isFalseStart() { return falseStart; }
    public long getCompletedAtMillis() { return completedAtMillis; }
    public boolean hasValidReaction() { return !falseStart && reactionMillis >= 0L; }
}

package com.alpharip.staffmod.prototypes.reactiontimetest;

/** Immutable UI-facing state for the reaction-time screen. */
public final class ReactionTimeSnapshot {
    private final ReactionTimePhase phase;
    private final int completedTrials;
    private final int totalTrials;
    private final long lastReactionMillis;
    private final boolean lastFalseStart;
    private final long elapsedMillis;
    private final long bestMillis;
    private final long averageMillis;

    public ReactionTimeSnapshot(ReactionTimePhase phase, int completedTrials, int totalTrials,
                                long lastReactionMillis, boolean lastFalseStart, long elapsedMillis,
                                long bestMillis, long averageMillis) {
        this.phase = phase;
        this.completedTrials = completedTrials;
        this.totalTrials = totalTrials;
        this.lastReactionMillis = lastReactionMillis;
        this.lastFalseStart = lastFalseStart;
        this.elapsedMillis = elapsedMillis;
        this.bestMillis = bestMillis;
        this.averageMillis = averageMillis;
    }
    public ReactionTimePhase getPhase() { return phase; }
    public int getCompletedTrials() { return completedTrials; }
    public int getTotalTrials() { return totalTrials; }
    public long getLastReactionMillis() { return lastReactionMillis; }
    public boolean wasLastFalseStart() { return lastFalseStart; }
    public long getElapsedMillis() { return elapsedMillis; }
    public long getBestMillis() { return bestMillis; }
    public long getAverageMillis() { return averageMillis; }
    public int getProgressPercent() {
        return totalTrials <= 0 ? 0 : Math.min(100, completedTrials * 100 / totalTrials);
    }
}

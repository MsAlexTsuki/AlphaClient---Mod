package com.alpharip.staffmod.AlphaCoins.engine;

/** Mutable period-specific progress for one immutable challenge definition. */
public final class ChallengeProgress {
    private final ChallengeDefinition definition;
    private final String periodKey;
    private long progress;
    private boolean claimed;

    public ChallengeProgress(ChallengeDefinition definition, String periodKey) {
        if (definition == null || periodKey == null || periodKey.trim().isEmpty()) {
            throw new IllegalArgumentException("Definition and period key are required.");
        }
        this.definition = definition;
        this.periodKey = periodKey;
    }

    public synchronized long add(long amount) {
        if (amount <= 0L || isComplete()) return 0L;
        long before = progress;
        progress = amount >= definition.getTarget() - progress
                ? definition.getTarget() : progress + amount;
        return progress - before;
    }

    public synchronized void restore(long savedProgress, boolean savedClaimed) {
        progress = Math.max(0L, Math.min(definition.getTarget(), savedProgress));
        claimed = savedClaimed && progress >= definition.getTarget();
    }

    public synchronized void markClaimed() {
        if (!isComplete()) throw new IllegalStateException("An incomplete challenge cannot be claimed.");
        claimed = true;
    }

    public ChallengeDefinition getDefinition() { return definition; }
    public String getPeriodKey() { return periodKey; }
    public synchronized long getProgress() { return progress; }
    public synchronized boolean isComplete() { return progress >= definition.getTarget(); }
    public synchronized boolean isClaimed() { return claimed; }
    public synchronized long getRemaining() { return Math.max(0L, definition.getTarget() - progress); }
}

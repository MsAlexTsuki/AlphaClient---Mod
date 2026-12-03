package com.alpharip.staffmod.alphalevelsystem;

/** Progress for one challenge instance, including its cadence period key. */
public final class ChallengeProgress {
    private final ChallengeDefinition definition;
    private final long progress;
    private final boolean completed;

    public ChallengeProgress(ChallengeDefinition definition, long progress) {
        this.definition = definition;
        this.progress = Math.max(0L, Math.min(progress, definition.getTarget()));
        this.completed = this.progress >= definition.getTarget();
    }

    public ChallengeDefinition getDefinition() { return definition; }
    public long getProgress() { return progress; }
    public boolean isCompleted() { return completed; }
    public int getProgressPercent() { return (int) Math.min(100L, progress * 100L / definition.getTarget()); }
}

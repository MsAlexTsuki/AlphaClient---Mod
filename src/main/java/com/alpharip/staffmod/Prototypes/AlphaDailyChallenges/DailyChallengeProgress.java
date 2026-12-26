package com.alpharip.staffmod.prototypes.alphadailychallenges;

import java.time.LocalDate;

/** Mutable progress for one challenge on one calendar day. */
public final class DailyChallengeProgress {
    private final DailyChallenge challenge;
    private final LocalDate date;
    private int progress;
    private LocalDate completedOn;

    public DailyChallengeProgress(DailyChallenge challenge, LocalDate date) {
        this.challenge = DailyChallengeValidator.require(challenge, "challenge");
        this.date = DailyChallengeValidator.require(date, "date");
    }
    public synchronized int addProgress(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
        if (isCompleted()) return progress;
        progress = Math.min(challenge.getTarget(), progress + amount);
        if (progress >= challenge.getTarget()) completedOn = date;
        return progress;
    }
    public DailyChallenge getChallenge() { return challenge; }
    public LocalDate getDate() { return date; }
    public synchronized int getProgress() { return progress; }
    public synchronized int getRemaining() { return Math.max(0, challenge.getTarget() - progress); }
    public synchronized boolean isCompleted() { return completedOn != null; }
    public synchronized DailyChallengeStatus getStatus() {
        if (isCompleted()) return DailyChallengeStatus.COMPLETED;
        return progress > 0 ? DailyChallengeStatus.IN_PROGRESS : DailyChallengeStatus.AVAILABLE;
    }
    public synchronized double getFraction() { return Math.min(1.0D, (double) progress / challenge.getTarget()); }
}

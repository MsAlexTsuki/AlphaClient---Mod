package com.alpharip.staffmod.prototypes.bowaccuracytracker;

public final class BowShot {
    private final BowShotOutcome outcome;
    private final long recordedAtMillis;

    public BowShot(BowShotOutcome outcome, long recordedAtMillis) {
        if (outcome == null) throw new IllegalArgumentException("outcome must not be null");
        if (recordedAtMillis < 0L) throw new IllegalArgumentException("recordedAtMillis must not be negative");
        this.outcome = outcome;
        this.recordedAtMillis = recordedAtMillis;
    }

    public BowShotOutcome getOutcome() { return outcome; }
    public long getRecordedAtMillis() { return recordedAtMillis; }
}
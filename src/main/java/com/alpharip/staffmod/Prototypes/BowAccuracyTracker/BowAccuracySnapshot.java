package com.alpharip.staffmod.prototypes.bowaccuracytracker;

public final class BowAccuracySnapshot {
    private final boolean sessionActive;
    private final boolean sessionFinished;
    private final BowAccuracySummary summary;
    private final int historySize;

    public BowAccuracySnapshot(boolean sessionActive, boolean sessionFinished,
                               BowAccuracySummary summary, int historySize) {
        this.sessionActive = sessionActive;
        this.sessionFinished = sessionFinished;
        this.summary = summary;
        this.historySize = historySize;
    }

    public boolean isSessionActive() { return sessionActive; }
    public boolean isSessionFinished() { return sessionFinished; }
    public BowAccuracySummary getSummary() { return summary; }
    public int getHistorySize() { return historySize; }
}
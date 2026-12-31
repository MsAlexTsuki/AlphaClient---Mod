package com.alpharip.staffmod.prototypes.bowaccuracytracker;

public final class BowAccuracyService {
    private final BowAccuracyConfig config;
    private final BowAccuracyHistory history;
    private BowAccuracySession session;

    public BowAccuracyService(BowAccuracyConfig config) {
        this.config = BowAccuracyValidator.validate(config);
        this.history = new BowAccuracyHistory(config.getHistoryLimit());
    }

    public synchronized void startSession() {
        session = new BowAccuracySession(System.currentTimeMillis());
    }

    public synchronized boolean recordHit() { return record(BowShotOutcome.HIT); }
    public synchronized boolean recordMiss() { return record(BowShotOutcome.MISS); }

    private boolean record(BowShotOutcome outcome) {
        if (session == null || session.isFinished()) return false;
        return session.record(new BowShot(outcome, System.currentTimeMillis()),
                config.getMaximumShotsPerSession());
    }

    public synchronized boolean undoLast() {
        return session != null && session.undoLast();
    }

    public synchronized void clearCurrentSession() {
        if (session != null) session.clear();
    }

    public synchronized BowAccuracySummary finishSession() {
        if (session == null) return null;
        session.finish(System.currentTimeMillis());
        BowAccuracySummary summary = currentSummary();
        history.add(summary);
        return summary;
    }

    public synchronized BowAccuracySummary currentSummary() {
        if (session == null) return new BowAccuracySummary(0, 0, 0, 0, 0.0D, 0L);
        return BowAccuracyStats.summarize(session.getShots(), session.getStartedAtMillis(),
                session.getEndedAtMillis(System.currentTimeMillis()));
    }

    public synchronized BowAccuracySnapshot snapshot() {
        return new BowAccuracySnapshot(session != null && !session.isFinished(),
                session != null && session.isFinished(), currentSummary(), history.size());
    }

    public BowAccuracyHistory getHistory() { return history; }
}
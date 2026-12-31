package com.alpharip.staffmod.prototypes.reactiontimetest;

import java.util.List;

/** Coordinates sessions and local session history. No network or account dependency. */
public final class ReactionTimeService {
    private final ReactionTimeConfig config;
    private final ReactionTimeStats stats = new ReactionTimeStats();
    private ReactionTimeSession session;
    private ReactionTimeResult lastSavedResult;

    public ReactionTimeService() { this(new ReactionTimeConfig()); }
    public ReactionTimeService(ReactionTimeConfig config) {
        if (config == null) throw new IllegalArgumentException("config must not be null");
        this.config = config;
    }

    public synchronized void startSession() {
        if (session != null && (session.getPhase() == ReactionTimePhase.WAITING
                || session.getPhase() == ReactionTimePhase.READY
                || session.getPhase() == ReactionTimePhase.RESULT
                || session.getPhase() == ReactionTimePhase.FALSE_START))
            throw new IllegalStateException("Finish or cancel the current session first");
        session = new ReactionTimeSession(config);
        session.start();
        lastSavedResult = null;
    }

    public synchronized void tick() { if (session != null) session.tick(); }

    public synchronized long press() {
        if (session == null) return -1L;
        return session.press();
    }

    public synchronized void continueSession() {
        requireSession().continueAfterResult();
    }

    public synchronized void cancelSession() {
        if (session != null) session.cancel();
    }

    public synchronized ReactionTimeResult finishAndStore() {
        ReactionTimeSession active = requireSession();
        if (active.getPhase() != ReactionTimePhase.FINISHED)
            throw new IllegalStateException("Complete all trials before saving");
        if (lastSavedResult == null) {
            lastSavedResult = active.createResult();
            stats.add(lastSavedResult, config.getMaximumHistoryEntries());
        }
        return lastSavedResult;
    }

    public synchronized ReactionTimeSnapshot snapshot() {
        if (session == null) {
            return new ReactionTimeSnapshot(ReactionTimePhase.IDLE, 0, config.getTrialCount(),
                    -1L, false, 0L, stats.getAllTimeBestMillis(), -1L);
        }
        List<ReactionTimeTrial> trials = session.getTrials();
        long best = -1L, sum = 0L;
        int valid = 0;
        for (ReactionTimeTrial trial : trials) {
            if (trial.hasValidReaction()) {
                long value = trial.getReactionMillis();
                if (best < 0L || value < best) best = value;
                sum += value;
                valid++;
            }
        }
        long average = valid == 0 ? -1L : sum / valid;
        return new ReactionTimeSnapshot(session.getPhase(), session.getCompletedTrials(),
                session.getTotalTrials(), session.getLastReactionMillis(),
                session.wasLastFalseStart(), session.getElapsedMillis(), best, average);
    }

    public synchronized ReactionTimeStats getStats() { return stats; }
    public ReactionTimeConfig getConfig() { return config; }
    public synchronized ReactionTimeSession getSession() { return session; }

    private ReactionTimeSession requireSession() {
        if (session == null) throw new IllegalStateException("No session exists");
        return session;
    }
}

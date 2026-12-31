package com.alpharip.staffmod.prototypes.reactiontimetest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Self-contained timed session. Call tick() regularly and pass input events to press(). */
public final class ReactionTimeSession {
    private final ReactionTimeConfig config;
    private final Random random;
    private final List<ReactionTimeTrial> trials = new ArrayList<ReactionTimeTrial>();
    private ReactionTimePhase phase = ReactionTimePhase.IDLE;
    private long sessionStartedNanos;
    private long waitUntilNanos;
    private long signalNanos;
    private long lastReactionMillis = -1L;
    private boolean lastFalseStart;

    public ReactionTimeSession(ReactionTimeConfig config) { this(config, new Random()); }

    public ReactionTimeSession(ReactionTimeConfig config, Random random) {
        if (config == null || random == null) throw new IllegalArgumentException("config and random are required");
        this.config = config;
        this.random = random;
    }

    public synchronized void start() {
        if (phase == ReactionTimePhase.WAITING || phase == ReactionTimePhase.READY)
            throw new IllegalStateException("A trial is already active");
        trials.clear();
        sessionStartedNanos = System.nanoTime();
        lastReactionMillis = -1L;
        lastFalseStart = false;
        beginNextTrial();
    }

    private void beginNextTrial() {
        if (trials.size() >= config.getTrialCount()) {
            phase = ReactionTimePhase.FINISHED;
            return;
        }
        int delay = config.getMinimumWaitMillis()
                + random.nextInt(config.getMaximumWaitMillis() - config.getMinimumWaitMillis() + 1);
        waitUntilNanos = System.nanoTime() + delay * 1000000L;
        signalNanos = -1L;
        lastReactionMillis = -1L;
        lastFalseStart = false;
        phase = ReactionTimePhase.WAITING;
    }

    public synchronized void tick() {
        if (phase == ReactionTimePhase.WAITING && System.nanoTime() >= waitUntilNanos) {
            signalNanos = System.nanoTime();
            phase = ReactionTimePhase.READY;
        }
    }

    /** Returns the measured time, or -1 when the input was an early start/ignored. */
    public synchronized long press() {
        long now = System.nanoTime();
        if (phase == ReactionTimePhase.WAITING) {
            lastFalseStart = true;
            lastReactionMillis = -1L;
            trials.add(new ReactionTimeTrial(trials.size() + 1, -1L, true, System.currentTimeMillis()));
            phase = trials.size() >= config.getTrialCount() ? ReactionTimePhase.FINISHED : ReactionTimePhase.FALSE_START;
            return -1L;
        }
        if (phase != ReactionTimePhase.READY) return -1L;
        lastReactionMillis = Math.max(0L, (now - signalNanos) / 1000000L);
        trials.add(new ReactionTimeTrial(trials.size() + 1, lastReactionMillis, false, System.currentTimeMillis()));
        phase = trials.size() >= config.getTrialCount() ? ReactionTimePhase.FINISHED : ReactionTimePhase.RESULT;
        return lastReactionMillis;
    }

    public synchronized void continueAfterResult() {
        if (phase != ReactionTimePhase.RESULT && phase != ReactionTimePhase.FALSE_START)
            throw new IllegalStateException("There is no completed trial to continue from");
        beginNextTrial();
    }

    public synchronized void cancel() {
        if (phase != ReactionTimePhase.IDLE && phase != ReactionTimePhase.FINISHED)
            phase = ReactionTimePhase.CANCELLED;
    }

    public synchronized void reset() {
        trials.clear();
        phase = ReactionTimePhase.IDLE;
        lastReactionMillis = -1L;
        lastFalseStart = false;
        signalNanos = -1L;
    }

    public synchronized ReactionTimePhase getPhase() { return phase; }
    public synchronized int getCompletedTrials() { return trials.size(); }
    public int getTotalTrials() { return config.getTrialCount(); }
    public synchronized long getLastReactionMillis() { return lastReactionMillis; }
    public synchronized boolean wasLastFalseStart() { return lastFalseStart; }
    public synchronized List<ReactionTimeTrial> getTrials() {
        return Collections.unmodifiableList(new ArrayList<ReactionTimeTrial>(trials));
    }
    public synchronized long getElapsedMillis() {
        if (sessionStartedNanos == 0L) return 0L;
        return Math.max(0L, (System.nanoTime() - sessionStartedNanos) / 1000000L);
    }
    public synchronized ReactionTimeResult createResult() {
        if (phase != ReactionTimePhase.FINISHED) throw new IllegalStateException("Session is not finished");
        return new ReactionTimeResult(trials, getElapsedMillis());
    }
}

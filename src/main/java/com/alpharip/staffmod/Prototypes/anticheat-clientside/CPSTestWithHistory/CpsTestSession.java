package com.alpharip.staffmod.cpstestwithhistory;

/** Mutable state for a single test; all mutations are synchronized. */
public final class CpsTestSession {
    private final String id;
    private final long startedAtMillis;
    private long endedAtMillis;
    private int clicks;
    private CpsTestState state;

    public CpsTestSession(String id, long startedAtMillis) {
        if (id == null || id.trim().isEmpty() || startedAtMillis < 0L) {
            throw new IllegalArgumentException("Session identity and start time are required.");
        }
        this.id = id;
        this.startedAtMillis = startedAtMillis;
        this.endedAtMillis = -1L;
        this.clicks = 0;
        this.state = CpsTestState.RUNNING;
    }

    public synchronized boolean recordClick(int maximumClicks) {
        if (state != CpsTestState.RUNNING || clicks >= maximumClicks) {
            return false;
        }
        clicks++;
        return true;
    }

    public synchronized boolean finish(long endedAt) {
        if (state != CpsTestState.RUNNING || endedAt < startedAtMillis) {
            return false;
        }
        endedAtMillis = endedAt;
        state = CpsTestState.COMPLETED;
        return true;
    }

    public synchronized boolean cancel(long endedAt) {
        if (state != CpsTestState.RUNNING || endedAt < startedAtMillis) {
            return false;
        }
        endedAtMillis = endedAt;
        state = CpsTestState.CANCELLED;
        return true;
    }

    public String getId() {
        return id;
    }

    public long getStartedAtMillis() {
        return startedAtMillis;
    }

    public synchronized long getEndedAtMillis() {
        return endedAtMillis;
    }

    public synchronized long getDurationMillis(long now) {
        long end = state == CpsTestState.RUNNING ? now : endedAtMillis;
        return Math.max(0L, end - startedAtMillis);
    }

    public synchronized int getClicks() {
        return clicks;
    }

    public synchronized CpsTestState getState() {
        return state;
    }
}

package com.alpharip.staffmod.cpstestwithhistory;

/** Immutable completed test result. */
public final class CpsTestResult {
    private final String sessionId;
    private final long startedAtMillis;
    private final long completedAtMillis;
    private final long durationMillis;
    private final int clicks;
    private final double cps;

    public CpsTestResult(String sessionId, long startedAtMillis,
                         long completedAtMillis, long durationMillis, int clicks) {
        if (sessionId == null || sessionId.trim().isEmpty()
                || startedAtMillis < 0L || completedAtMillis < startedAtMillis
                || durationMillis <= 0L || clicks < 0) {
            throw new IllegalArgumentException("Invalid CPS test result data.");
        }
        this.sessionId = sessionId;
        this.startedAtMillis = startedAtMillis;
        this.completedAtMillis = completedAtMillis;
        this.durationMillis = durationMillis;
        this.clicks = clicks;
        this.cps = clicks * 1000.0D / durationMillis;
    }

    public String getSessionId() {
        return sessionId;
    }

    public long getStartedAtMillis() {
        return startedAtMillis;
    }

    public long getCompletedAtMillis() {
        return completedAtMillis;
    }

    public long getDurationMillis() {
        return durationMillis;
    }

    public int getClicks() {
        return clicks;
    }

    public double getCps() {
        return cps;
    }
}

package com.alpharip.staffmod.cpstestwithhistory;

/** Immutable limits for one test and its retained result history. */
public final class CpsTestSettings {
    private final long maximumDurationMillis;
    private final int maximumClicks;
    private final int historyLimit;

    public CpsTestSettings(long maximumDurationMillis, int maximumClicks,
                           int historyLimit) {
        if (maximumDurationMillis < 1000L) {
            throw new IllegalArgumentException(
                "Maximum duration must be at least one second."
            );
        }
        if (maximumClicks < 1) {
            throw new IllegalArgumentException("Maximum clicks must be positive.");
        }
        if (historyLimit < 0 || historyLimit > 10000) {
            throw new IllegalArgumentException(
                "History limit must be between 0 and 10000."
            );
        }
        this.maximumDurationMillis = maximumDurationMillis;
        this.maximumClicks = maximumClicks;
        this.historyLimit = historyLimit;
    }

    public static CpsTestSettings defaults() {
        return new CpsTestSettings(60000L, 100000, 100);
    }

    public long getMaximumDurationMillis() {
        return maximumDurationMillis;
    }

    public int getMaximumClicks() {
        return maximumClicks;
    }

    public int getHistoryLimit() {
        return historyLimit;
    }
}

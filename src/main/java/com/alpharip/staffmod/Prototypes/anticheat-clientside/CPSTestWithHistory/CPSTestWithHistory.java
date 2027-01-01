package com.alpharip.staffmod.cpstestwithhistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Compatibility facade for the original CPS test and result-history idea.
 *
 * <p>The legacy Result data shape and addResult/getHistory methods remain
 * available. The expanded test workflow is exposed through getService().</p>
 */
public final class CPSTestWithHistory {
    private final List<Result> legacyHistory = new ArrayList<Result>();
    private final CpsTestService service;

    public CPSTestWithHistory() {
        this.service = new CpsTestService();
    }

    public CPSTestWithHistory(CpsTestService service) {
        if (service == null) {
            throw new IllegalArgumentException("Service must not be null.");
        }
        this.service = service;
    }

    public static final class Result {
        public final long durationMillis;
        public final int clicks;

        public Result(long durationMillis, int clicks) {
            this.durationMillis = Math.max(1L, durationMillis);
            this.clicks = Math.max(0, clicks);
        }

        public double getCps() {
            return clicks * 1000.0D / durationMillis;
        }
    }

    public synchronized void addResult(Result result) {
        if (result != null) {
            legacyHistory.add(result);
        }
    }

    public synchronized List<Result> getHistory() {
        return Collections.unmodifiableList(
            new ArrayList<Result>(legacyHistory)
        );
    }

    public CpsTestService getService() {
        return service;
    }
}

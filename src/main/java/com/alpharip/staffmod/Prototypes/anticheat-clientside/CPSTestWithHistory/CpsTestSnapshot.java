package com.alpharip.staffmod.cpstestwithhistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable UI-neutral view of the active test and recent history. */
public final class CpsTestSnapshot {
    private final CpsTestState state;
    private final int currentClicks;
    private final long elapsedMillis;
    private final double currentCps;
    private final List<CpsTestResult> history;

    public CpsTestSnapshot(CpsTestState state, int currentClicks,
                           long elapsedMillis, List<CpsTestResult> history) {
        if (state == null || history == null) {
            throw new IllegalArgumentException("Snapshot fields must not be null.");
        }
        this.state = state;
        this.currentClicks = currentClicks;
        this.elapsedMillis = Math.max(0L, elapsedMillis);
        this.currentCps = elapsedMillis <= 0L
            ? 0.0D : currentClicks * 1000.0D / elapsedMillis;
        this.history = Collections.unmodifiableList(
            new ArrayList<CpsTestResult>(history)
        );
    }

    public CpsTestState getState() {
        return state;
    }

    public int getCurrentClicks() {
        return currentClicks;
    }

    public long getElapsedMillis() {
        return elapsedMillis;
    }

    public double getCurrentCps() {
        return currentCps;
    }

    public List<CpsTestResult> getHistory() {
        return history;
    }
}

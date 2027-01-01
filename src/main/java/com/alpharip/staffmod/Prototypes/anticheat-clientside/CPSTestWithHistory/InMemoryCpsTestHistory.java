package com.alpharip.staffmod.cpstestwithhistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized, bounded, newest-first process-local result history. */
public final class InMemoryCpsTestHistory implements CpsTestHistory {
    private final List<CpsTestResult> results = new ArrayList<CpsTestResult>();

    @Override
    public synchronized void add(CpsTestResult result, int maximumEntries) {
        if (result == null || maximumEntries < 0) {
            throw new IllegalArgumentException("Result and history limit are invalid.");
        }
        if (maximumEntries == 0) {
            return;
        }
        results.add(0, result);
        while (results.size() > maximumEntries) {
            results.remove(results.size() - 1);
        }
    }

    @Override
    public synchronized List<CpsTestResult> snapshot() {
        return Collections.unmodifiableList(
            new ArrayList<CpsTestResult>(results)
        );
    }

    @Override
    public synchronized void clear() {
        results.clear();
    }
}

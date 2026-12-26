package com.alpharip.staffmod.prototypes.bowaccuracytracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class BowAccuracyHistory {
    private final int limit;
    private final List<BowAccuracySummary> entries = new ArrayList<BowAccuracySummary>();

    public BowAccuracyHistory(int limit) {
        if (limit < 1) throw new IllegalArgumentException("limit must be positive");
        this.limit = limit;
    }

    public synchronized void add(BowAccuracySummary summary) {
        if (summary == null) throw new IllegalArgumentException("summary must not be null");
        entries.add(summary);
        while (entries.size() > limit) entries.remove(0);
    }

    public synchronized List<BowAccuracySummary> getEntries() {
        return Collections.unmodifiableList(new ArrayList<BowAccuracySummary>(entries));
    }

    public synchronized int size() { return entries.size(); }
    public synchronized void clear() { entries.clear(); }
}
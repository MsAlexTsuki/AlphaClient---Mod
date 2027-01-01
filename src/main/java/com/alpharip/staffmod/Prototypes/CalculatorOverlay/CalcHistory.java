package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded newest-first history with defensive snapshots. */
public final class CalcHistory {
    private final List<CalcHistoryEntry> entries = new ArrayList<CalcHistoryEntry>();
    private final int capacity;
    public CalcHistory(int capacity) {
        if (capacity < 1 || capacity > 1000) throw new IllegalArgumentException("History capacity must be 1-1000.");
        this.capacity = capacity;
    }
    public synchronized void add(CalcHistoryEntry entry) {
        if (entry == null) throw new IllegalArgumentException("Entry is required.");
        entries.add(0, entry);
        while (entries.size() > capacity) entries.remove(entries.size() - 1);
    }
    public synchronized List<CalcHistoryEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<CalcHistoryEntry>(entries));
    }
    public synchronized void clear() { entries.clear(); }
}
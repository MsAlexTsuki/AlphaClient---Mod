package com.alpharip.staffmod.prototypes.breakreminder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded in-memory history implementation for the standalone prototype. */
public final class InMemoryBreakReminderHistoryStore implements BreakReminderHistoryStore {
    private final int maximumEntries;
    private final List<BreakReminderHistoryEntry> entries = new ArrayList<BreakReminderHistoryEntry>();

    public InMemoryBreakReminderHistoryStore(int maximumEntries) {
        if (maximumEntries < 1) throw new IllegalArgumentException("maximumEntries must be positive.");
        this.maximumEntries = maximumEntries;
    }

    @Override
    public synchronized void append(BreakReminderHistoryEntry entry) {
        if (entry == null) throw new IllegalArgumentException("entry is required.");
        entries.add(entry);
        while (entries.size() > maximumEntries) entries.remove(0);
    }

    @Override
    public synchronized List<BreakReminderHistoryEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<BreakReminderHistoryEntry>(entries));
    }
}

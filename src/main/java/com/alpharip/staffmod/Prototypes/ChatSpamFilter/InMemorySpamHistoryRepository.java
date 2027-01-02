package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class InMemorySpamHistoryRepository implements SpamHistoryRepository {
    private final List<SpamHistoryEntry> entries = new ArrayList<SpamHistoryEntry>();
    private final int capacity;

    public InMemorySpamHistoryRepository(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
    }

    public synchronized void add(SpamHistoryEntry entry) {
        if (entry == null) throw new IllegalArgumentException("entry is required");
        entries.add(entry);
        while (entries.size() > capacity) entries.remove(0);
    }

    public synchronized List<SpamHistoryEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<SpamHistoryEntry>(entries));
    }

    public synchronized void clear() { entries.clear(); }
    public synchronized int size() { return entries.size(); }
}
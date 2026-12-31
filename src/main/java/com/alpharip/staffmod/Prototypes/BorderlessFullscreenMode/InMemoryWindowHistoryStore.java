package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** Bounded, process-local transition history. */
public final class InMemoryWindowHistoryStore implements WindowHistoryStore {
    private final int limit;
    private final Deque<WindowTransitionRecord> records = new ArrayDeque<WindowTransitionRecord>();

    public InMemoryWindowHistoryStore(int limit) {
        if (limit < 1) {
            throw new IllegalArgumentException("History limit must be positive");
        }
        this.limit = limit;
    }

    @Override
    public synchronized void append(WindowTransitionRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("record is required");
        }
        records.addFirst(record);
        while (records.size() > limit) {
            records.removeLast();
        }
    }

    @Override
    public synchronized List<WindowTransitionRecord> newestFirst() {
        return Collections.unmodifiableList(new ArrayList<WindowTransitionRecord>(records));
    }
}

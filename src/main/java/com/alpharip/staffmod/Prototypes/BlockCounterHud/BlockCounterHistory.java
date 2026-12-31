package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Thread-safe bounded history of aggregate inventory snapshots. */
public final class BlockCounterHistory {
    private final List<BlockCounterHistoryEntry> entries =
            new ArrayList<BlockCounterHistoryEntry>();

    public synchronized void add(BlockCounterHistoryEntry entry, int limit) {
        if (entry == null) {
            return;
        }
        if (limit < 1) {
            throw new IllegalArgumentException("History limit must be positive.");
        }
        entries.add(entry);
        while (entries.size() > limit) {
            entries.remove(0);
        }
    }

    public synchronized List<BlockCounterHistoryEntry> snapshot() {
        return Collections.unmodifiableList(
                new ArrayList<BlockCounterHistoryEntry>(entries));
    }

    public synchronized void clear() {
        entries.clear();
    }
}

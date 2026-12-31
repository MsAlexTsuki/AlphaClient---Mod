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
        trim(limit);
    }

    public synchronized void replaceAll(
            List<BlockCounterHistoryEntry> replacements,
            int limit) {
        if (limit < 1) {
            throw new IllegalArgumentException("History limit must be positive.");
        }
        entries.clear();
        if (replacements != null) {
            for (BlockCounterHistoryEntry entry : replacements) {
                if (entry != null) {
                    entries.add(entry);
                }
            }
        }
        trim(limit);
    }

    public synchronized List<BlockCounterHistoryEntry> snapshot() {
        return Collections.unmodifiableList(
                new ArrayList<BlockCounterHistoryEntry>(entries));
    }

    public synchronized void clear() {
        entries.clear();
    }

    private void trim(int limit) {
        while (entries.size() > limit) {
            entries.remove(0);
        }
    }
}

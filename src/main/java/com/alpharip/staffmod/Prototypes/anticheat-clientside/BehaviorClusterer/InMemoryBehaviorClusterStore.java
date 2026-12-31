package com.alpharip.staffmod.Prototypes.BehaviorClusterer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized process-local store; entries are not persisted between runs. */
public final class InMemoryBehaviorClusterStore implements BehaviorClusterStore {
    private final List<BehaviorClusterEntry> entries =
            new ArrayList<BehaviorClusterEntry>();

    @Override
    public synchronized void add(BehaviorClusterEntry entry) {
        if (entry != null) {
            entries.add(entry);
        }
    }

    @Override
    public synchronized List<BehaviorClusterEntry> getAll() {
        return Collections.unmodifiableList(new ArrayList<BehaviorClusterEntry>(entries));
    }

    @Override
    public synchronized void clear() {
        entries.clear();
    }
}

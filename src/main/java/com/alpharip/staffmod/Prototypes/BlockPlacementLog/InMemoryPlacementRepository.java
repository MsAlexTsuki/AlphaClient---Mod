package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized bounded in-memory history with duplicate event-ID rejection. */
public final class InMemoryPlacementRepository implements PlacementRepository {
    private final int capacity;
    private final Map<String, PlacementRecord> entries = new LinkedHashMap<String, PlacementRecord>();

    public InMemoryPlacementRepository(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
    }
    public synchronized boolean append(PlacementRecord record) {
        if (record == null) throw new IllegalArgumentException("record is required");
        if (entries.containsKey(record.getEventId())) return false;
        entries.put(record.getEventId(), record);
        while (entries.size() > capacity) entries.remove(entries.keySet().iterator().next());
        return true;
    }
    public synchronized List<PlacementRecord> snapshot() {
        return Collections.unmodifiableList(new ArrayList<PlacementRecord>(entries.values()));
    }
    public synchronized void clear() { entries.clear(); }
}

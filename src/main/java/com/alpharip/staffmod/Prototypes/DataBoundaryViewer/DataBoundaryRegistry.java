package com.alpharip.staffmod.prototypes.databoundaryviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe in-memory registry. It does not read files or contact a server. */
public final class DataBoundaryRegistry {
    private final Map<String, DataBoundaryEntry> entries = new LinkedHashMap<String, DataBoundaryEntry>();

    public synchronized void register(DataBoundaryEntry entry) {
        DataBoundaryValidator.requireValid(entry);
        entries.put(entry.getId().trim(), entry);
    }

    public synchronized DataBoundaryEntry get(String id) {
        return id == null ? null : entries.get(id.trim());
    }

    public synchronized boolean remove(String id) {
        return id != null && entries.remove(id.trim()) != null;
    }

    public synchronized int size() { return entries.size(); }

    public synchronized void clear() { entries.clear(); }

    public synchronized DataBoundarySnapshot snapshot() {
        return new DataBoundarySnapshot(new ArrayList<DataBoundaryEntry>(entries.values()),
                System.currentTimeMillis());
    }
}

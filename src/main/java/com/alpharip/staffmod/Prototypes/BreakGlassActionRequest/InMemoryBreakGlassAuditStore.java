package com.alpharip.staffmod.prototypes.breakglass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded, synchronized process-local audit history. */
public final class InMemoryBreakGlassAuditStore implements BreakGlassAuditStore {
    private final int maximumEntries;
    private final List<BreakGlassAuditEntry> entries = new ArrayList<BreakGlassAuditEntry>();

    public InMemoryBreakGlassAuditStore(int maximumEntries) {
        if (maximumEntries < 1) throw new IllegalArgumentException("maximumEntries must be positive");
        this.maximumEntries = maximumEntries;
    }

    @Override
    public synchronized void append(BreakGlassAuditEntry entry) {
        if (entry == null) throw new IllegalArgumentException("entry is required");
        entries.add(entry);
        while (entries.size() > maximumEntries) entries.remove(0);
    }

    @Override
    public synchronized List<BreakGlassAuditEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<BreakGlassAuditEntry>(entries));
    }
}

package com.alpharip.staffmod.prototypes.databoundaryviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable point-in-time view of the in-memory registry. */
public final class DataBoundarySnapshot {
    private final List<DataBoundaryEntry> entries;
    private final long capturedAt;

    public DataBoundarySnapshot(List<DataBoundaryEntry> entries, long capturedAt) {
        List<DataBoundaryEntry> copy = entries == null
                ? new ArrayList<DataBoundaryEntry>()
                : new ArrayList<DataBoundaryEntry>(entries);
        this.entries = Collections.unmodifiableList(copy);
        this.capturedAt = capturedAt;
    }

    public List<DataBoundaryEntry> getEntries() { return entries; }
    public long getCapturedAt() { return capturedAt; }
    public int size() { return entries.size(); }
}

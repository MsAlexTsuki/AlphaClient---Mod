package com.alpharip.staffmod.Prototypes.BestMomentMarker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable copy of the marker collection and its revision. */
public final class MomentMarkerSnapshot {
    private final List<MomentMarkerEntry> entries;
    private final long revision;

    public MomentMarkerSnapshot(List<MomentMarkerEntry> values, long revision) {
        if (values == null || revision < 0L) {
            throw new IllegalArgumentException("Marker values and a non-negative revision are required.");
        }
        this.entries = Collections.unmodifiableList(
                new ArrayList<MomentMarkerEntry>(values));
        this.revision = revision;
    }

    public List<MomentMarkerEntry> getEntries() {
        return entries;
    }

    public long getRevision() {
        return revision;
    }

    public int size() {
        return entries.size();
    }

    public boolean isEmpty() {
        return entries.isEmpty();
    }
}

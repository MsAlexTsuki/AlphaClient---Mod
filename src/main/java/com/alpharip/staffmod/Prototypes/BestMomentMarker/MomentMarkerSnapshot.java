package com.alpharip.staffmod.Prototypes.BestMomentMarker;
import java.util.*;
/** Immutable copy of the marker collection and its revision. */
public final class MomentMarkerSnapshot {
    private final List<MomentMarkerEntry> entries;
    private final long revision;
    public MomentMarkerSnapshot(List<MomentMarkerEntry> values, long revision) {
        entries=Collections.unmodifiableList(new ArrayList<MomentMarkerEntry>(values));
        this.revision=revision;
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

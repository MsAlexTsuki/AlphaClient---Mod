package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable point-in-time copy of placement timestamps, retaining input order. */
public final class FastPlaceSnapshot {
    private final List<Long> timestampsMillis;

    public FastPlaceSnapshot(List<Long> timestampsMillis) {
        this.timestampsMillis = Collections.unmodifiableList(
                timestampsMillis == null ? new ArrayList<Long>() : new ArrayList<Long>(timestampsMillis));
    }

    public List<Long> getTimestampsMillis() { return timestampsMillis; }
    public int size() { return timestampsMillis.size(); }
    public boolean isEmpty() { return timestampsMillis.isEmpty(); }
}

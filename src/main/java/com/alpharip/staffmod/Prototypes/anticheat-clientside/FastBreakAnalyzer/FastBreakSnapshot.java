package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable defensive copy of recorded break-duration samples. */
public final class FastBreakSnapshot {
    private final List<Long> durationsMillis;

    public FastBreakSnapshot(List<Long> durationsMillis) {
        this.durationsMillis = Collections.unmodifiableList(
                durationsMillis == null ? new ArrayList<Long>() : new ArrayList<Long>(durationsMillis));
    }

    public List<Long> getDurationsMillis() { return durationsMillis; }
    public int size() { return durationsMillis.size(); }
    public boolean isEmpty() { return durationsMillis.isEmpty(); }
}

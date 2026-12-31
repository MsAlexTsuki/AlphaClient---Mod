package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable defensive copy preserving observation order. */
public final class MovementConsistencySnapshot {
    private final List<Double> values;
    public MovementConsistencySnapshot(List<Double> values) {
        this.values = Collections.unmodifiableList(values == null
                ? new ArrayList<Double>() : new ArrayList<Double>(values));
    }
    public List<Double> getValues() { return values; }
    public int getCount() { return values.size(); }
    public boolean isEmpty() { return values.isEmpty(); }
}

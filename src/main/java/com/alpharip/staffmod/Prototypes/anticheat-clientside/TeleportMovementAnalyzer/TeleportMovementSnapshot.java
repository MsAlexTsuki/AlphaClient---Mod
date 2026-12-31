package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable defensive copy of caller-supplied numeric observations. */
public final class TeleportMovementSnapshot {
    private final List<Double> values;

    public TeleportMovementSnapshot(List<Double> values) {
        List<Double> copy = values == null
                ? new ArrayList<Double>()
                : new ArrayList<Double>(values);
        this.values = Collections.unmodifiableList(copy);
    }

    public List<Double> getValues() {
        return values;
    }

    public int size() {
        return values.size();
    }
}

package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable, insertion-ordered copy of baseline observations. */
public final class MovementBaselineSnapshot {
    private final List<Double> observations;

    public MovementBaselineSnapshot(List<Double> observations) {
        List<Double> copy = observations == null
                ? new ArrayList<Double>() : new ArrayList<Double>(observations);
        this.observations = Collections.unmodifiableList(copy);
    }

    public List<Double> getObservations() { return observations; }
    public int size() { return observations.size(); }
    public boolean isEmpty() { return observations.isEmpty(); }
}

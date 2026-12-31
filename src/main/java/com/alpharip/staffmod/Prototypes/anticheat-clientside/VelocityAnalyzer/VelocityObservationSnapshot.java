package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable defensive copy of observations in their original insertion order. */
public final class VelocityObservationSnapshot {
    private final List<VelocityAnalyzer.Observation> observations;

    public VelocityObservationSnapshot(List<VelocityAnalyzer.Observation> observations) {
        List<VelocityAnalyzer.Observation> copy = observations == null
                ? new ArrayList<VelocityAnalyzer.Observation>()
                : new ArrayList<VelocityAnalyzer.Observation>(observations);
        this.observations = Collections.unmodifiableList(copy);
    }
    public List<VelocityAnalyzer.Observation> getObservations() { return observations; }
    public int size() { return observations.size(); }
}

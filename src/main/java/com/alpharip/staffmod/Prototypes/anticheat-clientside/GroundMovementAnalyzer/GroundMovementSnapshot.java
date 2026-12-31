package com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable ordered copy of ground-movement numeric observations. */
public final class GroundMovementSnapshot {
    private final List<Double> observations;

    public GroundMovementSnapshot(List<Double> observations) {
        this.observations = Collections.unmodifiableList(observations == null
                ? new ArrayList<Double>() : new ArrayList<Double>(observations));
    }

    public List<Double> getObservations() { return observations; }
    public int size() { return observations.size(); }
    public boolean isEmpty() { return observations.isEmpty(); }
}

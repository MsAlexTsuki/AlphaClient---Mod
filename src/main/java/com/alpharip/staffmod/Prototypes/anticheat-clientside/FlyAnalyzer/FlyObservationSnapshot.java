package com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer;

import com.alpharip.staffmod.staffops.ideas.FlyAnalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable, insertion-ordered copy of supplied flight observations. */
public final class FlyObservationSnapshot {
    private final List<FlyAnalyzer.Observation> observations;

    public FlyObservationSnapshot(List<FlyAnalyzer.Observation> observations) {
        this.observations = Collections.unmodifiableList(observations == null
                ? new ArrayList<FlyAnalyzer.Observation>()
                : new ArrayList<FlyAnalyzer.Observation>(observations));
    }

    public List<FlyAnalyzer.Observation> getObservations() { return observations; }
    public int size() { return observations.size(); }
    public boolean isEmpty() { return observations.isEmpty(); }
}

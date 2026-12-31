package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Synchronized process-local store; data is lost when the process ends. */
public final class InMemoryBehaviorBaselineStore implements BehaviorBaselineStore {
    private final List<BehaviorObservation> observations = new ArrayList<BehaviorObservation>();
    public synchronized void add(BehaviorObservation observation) {
        if (observation != null) observations.add(observation);
    }
    public synchronized List<BehaviorObservation> getAll() {
        return Collections.unmodifiableList(new ArrayList<BehaviorObservation>(observations));
    }
    public synchronized void clear() {
        observations.clear();
    }
}

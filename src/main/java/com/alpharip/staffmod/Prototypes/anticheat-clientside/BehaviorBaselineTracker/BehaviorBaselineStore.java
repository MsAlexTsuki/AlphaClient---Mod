package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;

import java.util.List;

/** Storage boundary for caller-provided observations. */
public interface BehaviorBaselineStore {
    void add(BehaviorObservation observation);
    List<BehaviorObservation> getAll();
    void clear();
}

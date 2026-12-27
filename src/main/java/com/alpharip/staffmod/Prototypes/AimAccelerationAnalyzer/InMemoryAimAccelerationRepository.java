package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized process-local repository; no disk or network persistence. */
public final class InMemoryAimAccelerationRepository implements AimAccelerationRepository {
    private final List<AimAccelerationSample> samples = new ArrayList<AimAccelerationSample>();
    public synchronized boolean add(AimAccelerationSample sample, int maximumSamples) {
        if (sample == null || maximumSamples < 1) { return false; }
        samples.add(sample);
        while (samples.size() > maximumSamples) { samples.remove(0); }
        return true;
    }
    public synchronized List<AimAccelerationSample> snapshot() {
        return Collections.unmodifiableList(new ArrayList<AimAccelerationSample>(samples));
    }
    public synchronized void clear() { samples.clear(); }
}

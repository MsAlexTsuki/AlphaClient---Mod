package com.alpharip.staffmod.Prototypes.AimAnalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized bounded repository; data exists only for this process. */
public final class InMemoryAimRepository implements AimRepository {
    private final int capacity;
    private final List<AimSample> samples = new ArrayList<AimSample>();
    public InMemoryAimRepository(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("Capacity must be positive");
        this.capacity = capacity;
    }
    @Override public synchronized boolean add(AimSample sample) {
        if (sample == null) return false;
        while (samples.size() >= capacity) samples.remove(0);
        samples.add(sample);
        return true;
    }
    @Override public synchronized List<AimSample> snapshot() {
        return Collections.unmodifiableList(new ArrayList<AimSample>(samples));
    }
    @Override public synchronized int size() { return samples.size(); }
    @Override public synchronized void clear() { samples.clear(); }
}
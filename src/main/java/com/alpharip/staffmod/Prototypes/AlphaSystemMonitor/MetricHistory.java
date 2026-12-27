package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class MetricHistory {
    private final int limit;
    private final List<MetricSnapshot> snapshots = new ArrayList<MetricSnapshot>();
    public MetricHistory(int limit) {
        if (limit < 1) throw new IllegalArgumentException("limit must be positive");
        this.limit = limit;
    }
    public synchronized void add(MetricSnapshot snapshot) {
        if (snapshot == null) throw new IllegalArgumentException("snapshot is required");
        snapshots.add(snapshot);
        while (snapshots.size() > limit) snapshots.remove(0);
    }
    public synchronized List<MetricSnapshot> getSnapshots() {
        return Collections.unmodifiableList(new ArrayList<MetricSnapshot>(snapshots));
    }
    public synchronized MetricSnapshot getLatest() { return snapshots.isEmpty() ? null : snapshots.get(snapshots.size() - 1); }
    public synchronized void clear() { snapshots.clear(); }
    public synchronized int size() { return snapshots.size(); }
}

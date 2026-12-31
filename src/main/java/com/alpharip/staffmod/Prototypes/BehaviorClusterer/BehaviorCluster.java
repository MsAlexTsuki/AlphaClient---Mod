package com.alpharip.staffmod.Prototypes.BehaviorClusterer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable view of one cluster, retaining insertion order and duplicate labels. */
public final class BehaviorCluster {
    private final String name;
    private final List<BehaviorClusterEntry> entries;

    public BehaviorCluster(String name, List<BehaviorClusterEntry> entries) {
        this.name = name;
        this.entries = Collections.unmodifiableList(new ArrayList<BehaviorClusterEntry>(entries));
    }
    public String getName() { return name; }
    public List<BehaviorClusterEntry> getEntries() { return entries; }
    public List<String> getLabels() {
        List<String> labels = new ArrayList<String>();
        for (BehaviorClusterEntry entry : entries) labels.add(entry.getLabel());
        return Collections.unmodifiableList(labels);
    }
    public int size() { return entries.size(); }
}

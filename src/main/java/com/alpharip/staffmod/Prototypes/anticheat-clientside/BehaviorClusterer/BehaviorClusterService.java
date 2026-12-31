package com.alpharip.staffmod.Prototypes.BehaviorClusterer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Coordinates validation, insertion-ordered grouping, snapshots, queries, and revisions. */
public final class BehaviorClusterService {
    private final BehaviorClusterStore store;
    private final BehaviorClusterValidator validator = new BehaviorClusterValidator();
    private long revision;
    private long sequence;

    public BehaviorClusterService() {
        this(new InMemoryBehaviorClusterStore());
    }

    public BehaviorClusterService(BehaviorClusterStore store) {
        if (store == null) {
            throw new IllegalArgumentException("store is required");
        }
        this.store = store;
        for (BehaviorClusterEntry entry : store.getAll()) {
            if (entry != null) {
                sequence = Math.max(sequence, entry.getSequence());
            }
        }
    }

    public synchronized boolean add(String clusterName, String label) {
        BehaviorClusterValidation validation = validator.validate(clusterName, label);
        if (!validation.isValid() || sequence == Long.MAX_VALUE) {
            return false;
        }

        String normalizedName = validator.normalize(clusterName);
        String normalizedLabel = validator.normalize(label);
        store.add(new BehaviorClusterEntry(
                normalizedName,
                normalizedLabel,
                sequence + 1L,
                System.currentTimeMillis()));
        sequence++;
        revision++;
        return true;
    }

    /** Preserves trimmed cluster lookup and insertion order of labels. */
    public synchronized List<String> getBehaviors(String clusterName) {
        if (clusterName == null) {
            return Collections.emptyList();
        }
        String key = clusterName.trim();
        List<String> result = new ArrayList<String>();
        for (BehaviorClusterEntry entry : store.getAll()) {
            if (entry.getClusterName().equals(key)) {
                result.add(entry.getLabel());
            }
        }
        return result.isEmpty()
                ? Collections.<String>emptyList()
                : Collections.unmodifiableList(result);
    }

    public synchronized BehaviorClusterSnapshot snapshot() {
        Map<String, List<BehaviorClusterEntry>> grouped =
                new LinkedHashMap<String, List<BehaviorClusterEntry>>();
        for (BehaviorClusterEntry entry : store.getAll()) {
            List<BehaviorClusterEntry> values = grouped.get(entry.getClusterName());
            if (values == null) {
                values = new ArrayList<BehaviorClusterEntry>();
                grouped.put(entry.getClusterName(), values);
            }
            values.add(entry);
        }

        List<BehaviorCluster> result = new ArrayList<BehaviorCluster>();
        for (Map.Entry<String, List<BehaviorClusterEntry>> item : grouped.entrySet()) {
            result.add(new BehaviorCluster(item.getKey(), item.getValue()));
        }
        return new BehaviorClusterSnapshot(result, revision, System.currentTimeMillis());
    }

    public synchronized List<BehaviorClusterEntry> query(BehaviorClusterQuery query) {
        List<BehaviorClusterEntry> result = new ArrayList<BehaviorClusterEntry>();
        for (BehaviorCluster cluster : snapshot().getClusters()) {
            for (BehaviorClusterEntry entry : cluster.getEntries()) {
                if (query == null || query.matches(entry)) {
                    result.add(entry);
                }
            }
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized int getClusterCount() {
        return snapshot().getClusters().size();
    }

    public synchronized int getEntryCount() {
        return store.getAll().size();
    }

    public synchronized long getRevision() {
        return revision;
    }

    public synchronized void clear() {
        store.clear();
        revision++;
    }
}

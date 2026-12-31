package com.alpharip.staffmod.prototypes.databoundaryviewer;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public final class DataBoundarySummary {
    private final int total;
    private final Map<DataStorageType, Integer> storageCounts;
    private final Map<DataSyncDirection, Integer> syncCounts;
    private final Map<DataBoundaryEvidence, Integer> evidenceCounts;

    public DataBoundarySummary(ListSource source) {
        EnumMap<DataStorageType, Integer> storage = new EnumMap<DataStorageType, Integer>(DataStorageType.class);
        EnumMap<DataSyncDirection, Integer> sync = new EnumMap<DataSyncDirection, Integer>(DataSyncDirection.class);
        EnumMap<DataBoundaryEvidence, Integer> evidence = new EnumMap<DataBoundaryEvidence, Integer>(DataBoundaryEvidence.class);
        int count = 0;
        if (source != null) {
            for (DataBoundaryEntry entry : source.entries()) {
                if (entry == null) continue;
                count++;
                increment(storage, entry.getStorageType());
                increment(sync, entry.getSyncDirection());
                increment(evidence, entry.getEvidence());
            }
        }
        total = count;
        storageCounts = Collections.unmodifiableMap(storage);
        syncCounts = Collections.unmodifiableMap(sync);
        evidenceCounts = Collections.unmodifiableMap(evidence);
    }

    public static DataBoundarySummary from(DataBoundarySnapshot snapshot) {
        return new DataBoundarySummary(new ListSource() {
            @Override public java.util.List<DataBoundaryEntry> entries() {
                return snapshot == null ? Collections.<DataBoundaryEntry>emptyList() : snapshot.getEntries();
            }
        });
    }

    private static <E extends Enum<E>> void increment(Map<E, Integer> map, E key) {
        if (key != null) map.put(key, map.containsKey(key) ? map.get(key) + 1 : 1);
    }

    public int getTotal() { return total; }
    public int getCount(DataStorageType type) { return value(storageCounts.get(type)); }
    public int getCount(DataSyncDirection direction) { return value(syncCounts.get(direction)); }
    public int getCount(DataBoundaryEvidence evidence) { return value(evidenceCounts.get(evidence)); }
    public Map<DataStorageType, Integer> getStorageCounts() { return storageCounts; }
    public Map<DataSyncDirection, Integer> getSyncCounts() { return syncCounts; }
    public Map<DataBoundaryEvidence, Integer> getEvidenceCounts() { return evidenceCounts; }
    private static int value(Integer value) { return value == null ? 0 : value; }

    public interface ListSource { java.util.List<DataBoundaryEntry> entries(); }
}

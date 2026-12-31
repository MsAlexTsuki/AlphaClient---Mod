package com.alpharip.staffmod.Prototypes.BestMomentMarker;

/**
 * Storage boundary for the latest moment-marker snapshot.
 * Implementations decide whether data is process-local or durable.
 */
public interface MomentMarkerStore {
    void save(MomentMarkerSnapshot snapshot);

    MomentMarkerSnapshot loadLatest();

    void clear();
}

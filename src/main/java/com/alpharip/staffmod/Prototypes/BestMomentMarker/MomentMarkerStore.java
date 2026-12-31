package com.alpharip.staffmod.Prototypes.BestMomentMarker;

import java.util.List;

/**
 * Storage boundary for moment-marker snapshots.
 * Implementations decide whether data is process-local or durable.
 */
public interface MomentMarkerStore {
    void save(MomentMarkerSnapshot snapshot);

    List<MomentMarkerSnapshot> loadAll();

    void clear();
}

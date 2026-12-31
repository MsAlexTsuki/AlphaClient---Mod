package com.alpharip.staffmod.Prototypes.BehaviorClusterer;

import java.util.List;

/** Storage boundary for ordered cluster entries. */
public interface BehaviorClusterStore {
    void add(BehaviorClusterEntry entry);
    List<BehaviorClusterEntry> getAll();
    void clear();
}

package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.List;

/** Storage boundary for captured state history. */
public interface BlockStateHistoryStore {
    void add(BlockStateHistoryEntry entry);
    List<BlockStateHistoryEntry> getRecent(int limit);
    void clear();
}

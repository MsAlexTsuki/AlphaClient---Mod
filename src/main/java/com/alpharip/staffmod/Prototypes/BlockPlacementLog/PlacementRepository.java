package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

import java.util.List;

/** Storage boundary for append, snapshot and clear operations. */
public interface PlacementRepository {
    boolean append(PlacementRecord record);
    List<PlacementRecord> snapshot();
    void clear();
}

package com.alpharip.staffmod.Prototypes.BlockBreaking;
public interface BlockBreakStore {
    void save(BlockBreakSnapshot snapshot);
    BlockBreakSnapshot load();
}

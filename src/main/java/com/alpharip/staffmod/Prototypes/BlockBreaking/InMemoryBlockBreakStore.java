package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class InMemoryBlockBreakStore implements BlockBreakStore {
    private BlockBreakSnapshot snapshot;
    public synchronized void save(BlockBreakSnapshot s) {
        snapshot=s;
    }
    public synchronized BlockBreakSnapshot load() {
        return snapshot;
    }
}

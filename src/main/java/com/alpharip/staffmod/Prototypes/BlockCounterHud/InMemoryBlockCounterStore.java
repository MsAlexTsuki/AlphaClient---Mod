package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class InMemoryBlockCounterStore implements BlockCounterStore {
    private BlockCounterSnapshot snapshot;
    public synchronized void save(BlockCounterSnapshot s) {
        snapshot=s;
    }
    public synchronized BlockCounterSnapshot load() {
        return snapshot;
    }
    public synchronized void clear() {
        snapshot=null;
    }
}

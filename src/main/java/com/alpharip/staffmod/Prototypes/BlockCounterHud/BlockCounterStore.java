package com.alpharip.staffmod.prototypes.blockcounterhud;
public interface BlockCounterStore {
    void save(BlockCounterSnapshot snapshot);
    BlockCounterSnapshot load();
    void clear();
}

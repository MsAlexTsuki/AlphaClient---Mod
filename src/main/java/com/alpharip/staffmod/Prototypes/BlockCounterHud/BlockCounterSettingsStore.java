package com.alpharip.staffmod.prototypes.blockcounterhud;
public interface BlockCounterSettingsStore {
    BlockCounterSettings load();
    void save(BlockCounterSettings settings);
}

package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class InMemoryBlockCounterSettingsStore implements BlockCounterSettingsStore {
    private BlockCounterSettings settings=BlockCounterSettings.defaults();
    public synchronized BlockCounterSettings load() {
        return settings;
    }
    public synchronized void save(BlockCounterSettings s) {
        if(s!=null)settings=s;
    }
}

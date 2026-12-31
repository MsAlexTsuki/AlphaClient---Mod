package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Process-local settings store for development and tests. */
public final class InMemoryBlockCounterSettingsStore implements BlockCounterSettingsStore {
    private BlockCounterSettings settings = BlockCounterSettings.defaults();

    @Override
    public synchronized BlockCounterSettings load() {
        return settings;
    }

    @Override
    public synchronized void save(BlockCounterSettings replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Block-counter settings are required.");
        }
        settings = replacement;
    }
}

package com.alpharip.staffmod.prototypes.blockitemuse;

/** Process-local settings store for development and tests. */
public final class InMemoryUseConfigStore implements UseConfigStore {
    private UseSettings settings;

    @Override
    public synchronized UseSettings load() {
        return settings;
    }

    @Override
    public synchronized void save(UseSettings replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Use settings are required.");
        }
        settings = replacement;
    }
}

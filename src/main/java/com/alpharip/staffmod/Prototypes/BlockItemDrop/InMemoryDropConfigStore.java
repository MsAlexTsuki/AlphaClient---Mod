package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Process-local settings store for development and tests. */
public final class InMemoryDropConfigStore implements DropConfigStore {
    private DropSettings settings;

    @Override
    public synchronized DropSettings load() {
        return settings;
    }

    @Override
    public synchronized void save(DropSettings replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Drop settings are required.");
        }
        settings = replacement;
    }
}

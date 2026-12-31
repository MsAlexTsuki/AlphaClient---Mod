package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Process-local snapshot store; data is lost when the process ends. */
public final class InMemoryDropStore implements DropStore {
    private DropSnapshot snapshot;

    @Override
    public synchronized void save(DropSnapshot replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Drop snapshot is required.");
        }
        snapshot = replacement;
    }

    @Override
    public synchronized DropSnapshot load() {
        return snapshot;
    }
}

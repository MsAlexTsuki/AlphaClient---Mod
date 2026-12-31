package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Process-local snapshot store; data is lost when the process ends. */
public final class InMemoryBlockCounterStore implements BlockCounterStore {
    private BlockCounterSnapshot snapshot;

    @Override
    public synchronized void save(BlockCounterSnapshot replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Block-counter snapshot is required.");
        }
        snapshot = replacement;
    }

    @Override
    public synchronized BlockCounterSnapshot load() {
        return snapshot;
    }

    @Override
    public synchronized void clear() {
        snapshot = null;
    }
}

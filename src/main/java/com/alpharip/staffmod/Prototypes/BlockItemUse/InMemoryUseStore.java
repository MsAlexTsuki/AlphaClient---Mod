package com.alpharip.staffmod.prototypes.blockitemuse;

/** Process-local snapshot store; data is lost when the process ends. */
public final class InMemoryUseStore implements UseStore {
    private UseSnapshot snapshot;

    @Override
    public synchronized void save(UseSnapshot replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Use snapshot is required.");
        }
        snapshot = replacement;
    }

    @Override
    public synchronized UseSnapshot load() {
        return snapshot;
    }
}

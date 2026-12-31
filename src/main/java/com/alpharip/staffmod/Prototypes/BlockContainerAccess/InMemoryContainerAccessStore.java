package com.alpharip.staffmod.prototypes.blockcontaineraccess;

/** Process-local snapshot store; data is lost when the process ends. */
public final class InMemoryContainerAccessStore implements ContainerAccessStore {
    private ContainerAccessSnapshot snapshot;

    @Override
    public synchronized void save(ContainerAccessSnapshot replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Container-access snapshot is required.");
        }
        snapshot = replacement;
    }

    @Override
    public synchronized ContainerAccessSnapshot load() {
        return snapshot;
    }

    @Override
    public synchronized void clear() {
        snapshot = null;
    }
}

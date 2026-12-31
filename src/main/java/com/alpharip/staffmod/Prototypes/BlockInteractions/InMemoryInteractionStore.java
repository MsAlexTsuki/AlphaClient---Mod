package com.alpharip.staffmod.prototypes.blockinteractions;

/** Process-local snapshot store; data is lost when the process ends. */
public final class InMemoryInteractionStore implements InteractionStore {
    private InteractionSnapshot snapshot;

    @Override
    public synchronized void save(InteractionSnapshot replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Interaction snapshot is required.");
        }
        snapshot = replacement;
    }

    @Override
    public synchronized InteractionSnapshot load() {
        return snapshot;
    }
}

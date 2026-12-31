package com.alpharip.staffmod.prototypes.blockinteractions;

/** Process-local settings store for development and tests. */
public final class InMemoryInteractionConfigStore implements InteractionConfigStore {
    private InteractionSettings settings;

    @Override
    public synchronized InteractionSettings load() {
        return settings;
    }

    @Override
    public synchronized void save(InteractionSettings replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Interaction settings are required.");
        }
        settings = replacement;
    }
}

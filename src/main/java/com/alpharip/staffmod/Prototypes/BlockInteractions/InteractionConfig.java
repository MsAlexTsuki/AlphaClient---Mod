package com.alpharip.staffmod.prototypes.blockinteractions;

/** Synchronized holder for the current immutable interaction settings. */
public final class InteractionConfig {
    private InteractionSettings settings = InteractionDefaults.settings();

    public synchronized InteractionSettings get() {
        return settings;
    }

    public synchronized void set(InteractionSettings replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Interaction settings are required.");
        }
        settings = replacement;
    }
}

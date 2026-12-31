package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InMemoryInteractionConfigStore implements InteractionConfigStore {
    private InteractionSettings settings;
    public synchronized InteractionSettings load() {
        return settings;
    }
    public synchronized void save(InteractionSettings s) {
        settings=s;
    }
}

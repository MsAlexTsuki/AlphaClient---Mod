package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InMemoryInteractionStore implements InteractionStore {
    private InteractionSnapshot value;
    public synchronized void save(InteractionSnapshot s) {
        value=s;
    }
    public synchronized InteractionSnapshot load() {
        return value;
    }
}

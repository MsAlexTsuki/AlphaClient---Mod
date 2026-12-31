package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class InMemoryDropConfigStore implements DropConfigStore {
    private DropSettings settings;
    public synchronized DropSettings load() {
        return settings;
    }
    public synchronized void save(DropSettings s) {
        settings=s;
    }
}

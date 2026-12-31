package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class InMemoryDropStore implements DropStore {
    private DropSnapshot value;
    public synchronized void save(DropSnapshot s) {
        value=s;
    }
    public synchronized DropSnapshot load() {
        return value;
    }
}

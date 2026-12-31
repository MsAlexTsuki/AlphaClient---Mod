package com.alpharip.staffmod.prototypes.blockitemuse;
public final class InMemoryUseStore implements UseStore {
    private UseSnapshot value;
    public synchronized void save(UseSnapshot s) {
        value=s;
    }
    public synchronized UseSnapshot load() {
        return value;
    }
}

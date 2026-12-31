package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class InMemoryContainerAccessStore implements ContainerAccessStore {
    private ContainerAccessSnapshot value;
    public synchronized void save(ContainerAccessSnapshot s) {
        value=s;
    }
    public synchronized ContainerAccessSnapshot load() {
        return value;
    }
    public synchronized void clear() {
        value=null;
    }
}

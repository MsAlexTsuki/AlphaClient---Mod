package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessPersistenceService {
    private final ContainerAccessStore store;
    public ContainerAccessPersistenceService(ContainerAccessStore s) {
        if(s==null)throw new IllegalArgumentException("store");
        store=s;
    }
    public void save(ContainerAccessSnapshot s) {
        store.save(s);
    }
    public ContainerAccessSnapshot load() {
        return store.load();
    }
    public void clear() {
        store.clear();
    }
}

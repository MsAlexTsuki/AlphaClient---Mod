package com.alpharip.staffmod.prototypes.blockcontaineraccess;

/** Saves and loads complete container-access snapshots through a store boundary. */
public final class ContainerAccessPersistenceService {
    private final ContainerAccessStore store;

    public ContainerAccessPersistenceService(ContainerAccessStore store) {
        if (store == null) {
            throw new IllegalArgumentException("Container-access store is required.");
        }
        this.store = store;
    }

    public void save(ContainerAccessSnapshot snapshot) {
        if (snapshot == null) {
            throw new IllegalArgumentException("Snapshot is required.");
        }
        store.save(snapshot);
    }

    public ContainerAccessSnapshot load() {
        return store.load();
    }

    public void clear() {
        store.clear();
    }
}

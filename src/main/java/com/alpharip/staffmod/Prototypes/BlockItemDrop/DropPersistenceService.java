package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Saves and restores validated snapshots through the configured store. */
public final class DropPersistenceService {
    private final DropStore store;

    public DropPersistenceService(DropStore store) {
        if (store == null) {
            throw new IllegalArgumentException("Drop store is required.");
        }
        this.store = store;
    }

    public void save(DropModule module) {
        if (module == null) {
            throw new IllegalArgumentException("Drop module is required.");
        }
        store.save(module.snapshot());
    }

    public DropSnapshot load() {
        return store.load();
    }

    public boolean restore(DropModule module) {
        if (module == null) {
            throw new IllegalArgumentException("Drop module is required.");
        }
        DropSnapshot snapshot = store.load();
        return snapshot != null && module.restore(snapshot);
    }

    public boolean restoreRules(DropSnapshot snapshot, DropRuleRegistry registry) {
        return snapshot != null
                && registry != null
                && registry.replaceAll(snapshot.getRules()).isValid();
    }
}

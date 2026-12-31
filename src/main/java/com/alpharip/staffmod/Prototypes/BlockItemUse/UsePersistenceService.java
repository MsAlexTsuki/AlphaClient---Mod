package com.alpharip.staffmod.prototypes.blockitemuse;

/** Saves and restores complete item-use snapshots through a store boundary. */
public final class UsePersistenceService {
    private final UseStore store;

    public UsePersistenceService(UseStore store) {
        if (store == null) {
            throw new IllegalArgumentException("Store is required.");
        }
        this.store = store;
    }

    public void save(UseModule module) {
        if (module == null) {
            throw new IllegalArgumentException("Module is required.");
        }
        store.save(module.snapshot());
    }

    public UseSnapshot load() {
        return store.load();
    }

    public boolean restore(UseModule module) {
        if (module == null) {
            throw new IllegalArgumentException("Module is required.");
        }
        UseSnapshot snapshot = store.load();
        return snapshot != null && module.restore(snapshot);
    }

    public UseRuleValidation restoreRules(UseSnapshot snapshot, UseRuleRegistry registry) {
        if (snapshot == null || registry == null) {
            return new UseRuleValidation(
                    java.util.Collections.singletonList(
                            "Snapshot and registry are required."));
        }
        return registry.replaceAll(snapshot.getRules());
    }

    public void clear() {
        store.clear();
    }
}

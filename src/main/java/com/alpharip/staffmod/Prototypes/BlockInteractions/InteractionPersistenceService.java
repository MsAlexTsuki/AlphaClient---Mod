package com.alpharip.staffmod.prototypes.blockinteractions;

/** Snapshot persistence boundary. The included store is process-local. */
public final class InteractionPersistenceService {
    private final InteractionStore store;

    public InteractionPersistenceService(InteractionStore store) {
        if (store == null) {
            throw new IllegalArgumentException("store required");
        }
        this.store = store;
    }

    public void save(InteractionModule module) {
        if (module == null) {
            throw new IllegalArgumentException("module required");
        }
        store.save(module.snapshot());
    }

    public InteractionSnapshot load() {
        return store.load();
    }

    public boolean restore(InteractionModule module) {
        if (module == null) {
            throw new IllegalArgumentException("module required");
        }
        InteractionSnapshot snapshot = store.load();
        return snapshot != null && module.restore(snapshot);
    }

    public void restoreRules(InteractionSnapshot snapshot, InteractionRuleRegistry registry) {
        if (snapshot == null || registry == null) {
            throw new IllegalArgumentException("Snapshot and rule registry are required.");
        }
        InteractionRuleValidation validation = registry.replaceAll(snapshot.getRules());
        if (!validation.isValid()) {
            throw new IllegalArgumentException(
                    "Snapshot contains invalid rules: " + validation.getErrors());
        }
    }
}

package com.alpharip.staffmod.Prototypes.BlockAttacks;

/** Snapshot persistence boundary. The supplied in-memory store is process-local. */
public final class AttackRestrictionPersistenceService {
    private final AttackRestrictionStore store;

    public AttackRestrictionPersistenceService(AttackRestrictionStore store) {
        if (store == null) {
            throw new IllegalArgumentException("store required");
        }
        this.store = store;
    }

    public void save(AttackRestrictionService service) {
        if (service == null) {
            throw new IllegalArgumentException("service required");
        }
        store.save(service.snapshot());
    }

    public AttackRestrictionSnapshot load() {
        return store.load();
    }
}

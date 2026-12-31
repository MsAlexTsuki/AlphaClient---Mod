package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class AttackRestrictionPersistenceService {
    private final AttackRestrictionStore store;
    public AttackRestrictionPersistenceService(AttackRestrictionStore s) {
        if(s==null)throw new IllegalArgumentException("store required");
        store=s;
    }
    public void save(AttackRestrictionService service) {
        store.save(service.snapshot());
    }
    public AttackRestrictionSnapshot load() {
        return store.load();
    }
}

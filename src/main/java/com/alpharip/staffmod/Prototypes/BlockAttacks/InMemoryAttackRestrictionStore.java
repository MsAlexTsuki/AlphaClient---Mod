package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class InMemoryAttackRestrictionStore implements AttackRestrictionStore {
    private AttackRestrictionSnapshot snapshot;
    public synchronized void save(AttackRestrictionSnapshot s) {
        snapshot=s;
    }
    public synchronized AttackRestrictionSnapshot load() {
        return snapshot;
    }
}

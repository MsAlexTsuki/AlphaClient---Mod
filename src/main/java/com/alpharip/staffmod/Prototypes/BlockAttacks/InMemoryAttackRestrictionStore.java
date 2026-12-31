package com.alpharip.staffmod.Prototypes.BlockAttacks;

/** Process-local snapshot store; data is lost when the process ends. */
public final class InMemoryAttackRestrictionStore implements AttackRestrictionStore {
    private AttackRestrictionSnapshot snapshot;

    @Override
    public synchronized void save(AttackRestrictionSnapshot replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Attack restriction snapshot is required.");
        }
        snapshot = replacement;
    }

    @Override
    public synchronized AttackRestrictionSnapshot load() {
        return snapshot;
    }
}

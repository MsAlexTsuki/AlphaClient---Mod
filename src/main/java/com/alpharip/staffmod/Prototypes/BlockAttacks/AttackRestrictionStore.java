package com.alpharip.staffmod.Prototypes.BlockAttacks;
public interface AttackRestrictionStore {
    void save(AttackRestrictionSnapshot snapshot);
    AttackRestrictionSnapshot load();
}

package com.alpharip.staffmod.Prototypes.BlockAttacks;
public interface AttackPermission {
    boolean mayManageRestrictions(String actorId);
    boolean mayBypassRestrictions(String actorId);
}

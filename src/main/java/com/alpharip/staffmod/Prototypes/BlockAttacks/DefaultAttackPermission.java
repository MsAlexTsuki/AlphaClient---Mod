package com.alpharip.staffmod.Prototypes.BlockAttacks;
/** Deny-by-default permission adapter; a real rank/permission provider must be supplied by integration. */
public final class DefaultAttackPermission implements AttackPermission {
    public boolean mayManageRestrictions(String id) {
        return false;
    }
    public boolean mayBypassRestrictions(String id) {
        return false;
    }
}

package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Denies management and bypass until a trusted external provider is supplied. */
public final class DenyByDefaultDropPermission implements DropPermission {
    @Override
    public boolean canManage(String actorId) {
        return false;
    }

    @Override
    public boolean canBypass(String actorId) {
        return false;
    }
}

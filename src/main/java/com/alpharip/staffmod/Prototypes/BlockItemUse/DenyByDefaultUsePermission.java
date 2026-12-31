package com.alpharip.staffmod.prototypes.blockitemuse;

/** Denies management and bypass until an external trusted provider is supplied. */
public final class DenyByDefaultUsePermission implements UsePermission {
    @Override
    public boolean canManage(String actorId) {
        return false;
    }

    @Override
    public boolean canBypass(String actorId) {
        return false;
    }
}

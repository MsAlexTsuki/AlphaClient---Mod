package com.alpharip.staffmod.prototypes.blockinteractions;
public final class DenyByDefaultInteractionPermission implements InteractionPermission {
    public boolean canManage(String id) {
        return false;
    }
    public boolean canBypass(String id) {
        return false;
    }
}

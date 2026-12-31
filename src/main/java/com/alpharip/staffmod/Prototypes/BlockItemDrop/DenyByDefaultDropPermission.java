package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DenyByDefaultDropPermission implements DropPermission {
    public boolean canManage(String id) {
        return false;
    }
    public boolean canBypass(String id) {
        return false;
    }
}

package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class DenyByDefaultContainerAccessPermission implements ContainerAccessPermission {
    public boolean canManage(String id) {
        return false;
    }
    public boolean canBypass(String id, ContainerAccessContext c) {
        return false;
    }
}

package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public interface ContainerAccessPermission {
    boolean canManage(String actorId);
    boolean canBypass(String actorId, ContainerAccessContext context);
}

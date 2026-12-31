package com.alpharip.staffmod.prototypes.blockitemuse;
public interface UsePermission {
    boolean canManage(String actorId);
    boolean canBypass(String actorId);
}

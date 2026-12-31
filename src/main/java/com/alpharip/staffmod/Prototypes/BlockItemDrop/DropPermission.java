package com.alpharip.staffmod.prototypes.blockitemdrop;
public interface DropPermission {
    boolean canManage(String actorId);
    boolean canBypass(String actorId);
}

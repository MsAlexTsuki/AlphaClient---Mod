package com.alpharip.staffmod.prototypes.blockinteractions;
public interface InteractionPermission {
    boolean canManage(String actorId);
    boolean canBypass(String actorId);
}

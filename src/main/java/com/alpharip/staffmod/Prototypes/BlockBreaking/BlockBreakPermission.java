package com.alpharip.staffmod.Prototypes.BlockBreaking;
public interface BlockBreakPermission {
    boolean mayManage(String actorId);
    boolean mayBypass(String actorId);
}

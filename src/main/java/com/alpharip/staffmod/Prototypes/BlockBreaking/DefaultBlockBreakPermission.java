package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class DefaultBlockBreakPermission implements BlockBreakPermission {
    public boolean mayManage(String id) {
        return false;
    }
    public boolean mayBypass(String id) {
        return false;
    }
}

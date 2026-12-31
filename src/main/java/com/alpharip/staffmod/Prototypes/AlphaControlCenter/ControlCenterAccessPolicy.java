package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

public interface ControlCenterAccessPolicy {
    boolean hasPermission(String actorId, ControlCenterPermission permission, String moduleId);
}

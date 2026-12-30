package com.alpharip.staffmod.detectioncenter.permissionguard;

/** Small permission gate for callers; permission sources must be supplied externally. */
public class DetectionPermissionGuard {
    public boolean isAllowed(boolean hasPermission) {
        return hasPermission;
    }
}

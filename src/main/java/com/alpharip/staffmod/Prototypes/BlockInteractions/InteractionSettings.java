package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionSettings {
    private final boolean enabled, auditAllowed, auditDenied, defaultAllow;
    private final int historyLimit;
    public InteractionSettings(boolean e, boolean aa, boolean ad, boolean da, int limit) {
        if(limit<1)throw new IllegalArgumentException();
        enabled=e;
        auditAllowed=aa;
        auditDenied=ad;
        defaultAllow=da;
        historyLimit=limit;
    }
    public boolean isEnabled() {
        return enabled;
    }
    public boolean isAuditAllowed() {
        return auditAllowed;
    }
    public boolean isAuditDenied() {
        return auditDenied;
    }
    public boolean isDefaultAllow() {
        return defaultAllow;
    }
    public int getHistoryLimit() {
        return historyLimit;
    }
}

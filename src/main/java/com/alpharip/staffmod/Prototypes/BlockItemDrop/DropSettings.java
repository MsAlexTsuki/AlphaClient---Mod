package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropSettings {
    private final boolean enabled, auditAllowed, auditDenied, defaultAllow;
    private final int historyLimit;
    private final long cooldownMillis;
    public DropSettings(boolean e, boolean aa, boolean ad, boolean fallback, int limit, long cooldown) {
        if(limit<1||cooldown<0)throw new IllegalArgumentException();
        enabled=e;
        auditAllowed=aa;
        auditDenied=ad;
        defaultAllow=fallback;
        historyLimit=limit;
        cooldownMillis=cooldown;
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
    public long getCooldownMillis() {
        return cooldownMillis;
    }
}

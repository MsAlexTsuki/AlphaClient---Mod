package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseSettings {
    private final boolean enabled, auditAllowed, auditDenied, defaultAllow;
    private final int limit;
    private final long cooldown;
    public UseSettings(boolean e, boolean aa, boolean ad, boolean f, int l, long c) {
        if(l<1||c<0)throw new IllegalArgumentException();
        enabled=e;
        auditAllowed=aa;
        auditDenied=ad;
        defaultAllow=f;
        limit=l;
        cooldown=c;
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
    public int getLimit() {
        return limit;
    }
    public long getCooldown() {
        return cooldown;
    }
}

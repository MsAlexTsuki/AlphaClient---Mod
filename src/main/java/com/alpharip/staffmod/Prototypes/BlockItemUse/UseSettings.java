package com.alpharip.staffmod.prototypes.blockitemuse;

/** Immutable policy, audit-retention and cooldown settings. */
public final class UseSettings {
    private final boolean enabled;
    private final boolean auditAllowed;
    private final boolean auditDenied;
    private final boolean defaultAllow;
    private final int limit;
    private final long cooldown;

    public UseSettings(
            boolean enabled,
            boolean auditAllowed,
            boolean auditDenied,
            boolean defaultAllow,
            int limit,
            long cooldown) {
        if (limit < 1 || cooldown < 0L) {
            throw new IllegalArgumentException("History limit and cooldown are invalid.");
        }
        this.enabled = enabled;
        this.auditAllowed = auditAllowed;
        this.auditDenied = auditDenied;
        this.defaultAllow = defaultAllow;
        this.limit = limit;
        this.cooldown = cooldown;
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

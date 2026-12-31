package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Immutable policy, audit and cooldown settings for item-drop restrictions. */
public final class DropSettings {
    private final boolean enabled;
    private final boolean auditAllowed;
    private final boolean auditDenied;
    private final boolean defaultAllow;
    private final int historyLimit;
    private final long cooldownMillis;

    public DropSettings(
            boolean enabled,
            boolean auditAllowed,
            boolean auditDenied,
            boolean defaultAllow,
            int historyLimit,
            long cooldownMillis) {
        if (historyLimit < 1) {
            throw new IllegalArgumentException("History limit must be positive.");
        }
        if (cooldownMillis < 0L) {
            throw new IllegalArgumentException("Cooldown cannot be negative.");
        }
        this.enabled = enabled;
        this.auditAllowed = auditAllowed;
        this.auditDenied = auditDenied;
        this.defaultAllow = defaultAllow;
        this.historyLimit = historyLimit;
        this.cooldownMillis = cooldownMillis;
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

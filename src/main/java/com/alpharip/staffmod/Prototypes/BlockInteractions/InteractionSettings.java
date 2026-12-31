package com.alpharip.staffmod.prototypes.blockinteractions;

/** Immutable settings for interaction policy, audit and cooldown behavior. */
public final class InteractionSettings {
    private final boolean enabled;
    private final boolean auditAllowed;
    private final boolean auditDenied;
    private final boolean defaultAllow;
    private final int historyLimit;
    private final long cooldownMillis;

    public InteractionSettings(
            boolean enabled,
            boolean auditAllowed,
            boolean auditDenied,
            boolean defaultAllow,
            int historyLimit) {
        this(enabled, auditAllowed, auditDenied, defaultAllow, historyLimit, 0L);
    }

    public InteractionSettings(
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

    public static InteractionSettings defaults() {
        return new InteractionSettings(true, true, true, true, 500, 0L);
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

package com.alpharip.staffmod.prototypes.blockcontaineraccess;

/** Immutable runtime policy for container access evaluation. */
public final class ContainerAccessPolicy {
    private final boolean enabled;
    private final boolean audit;
    private final ContainerAccessDecision fallback;
    private final int historyLimit;
    private final long cooldownMillis;

    public ContainerAccessPolicy(
            boolean enabled,
            ContainerAccessDecision fallback,
            boolean audit,
            int historyLimit) {
        this(enabled, fallback, audit, historyLimit, 0L);
    }

    public ContainerAccessPolicy(
            boolean enabled,
            ContainerAccessDecision fallback,
            boolean audit,
            int historyLimit,
            long cooldownMillis) {
        if (cooldownMillis < 0L) {
            throw new IllegalArgumentException("Cooldown cannot be negative.");
        }
        this.enabled = enabled;
        this.fallback = fallback == null ? ContainerAccessDecision.ALLOW : fallback;
        this.audit = audit;
        this.historyLimit = Math.max(1, historyLimit);
        this.cooldownMillis = cooldownMillis;
    }

    public static ContainerAccessPolicy defaults() {
        return new ContainerAccessPolicy(true, ContainerAccessDecision.ALLOW, true, 500, 0L);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public ContainerAccessDecision getFallback() {
        return fallback;
    }

    public boolean isAuditEnabled() {
        return audit;
    }

    public int getHistoryLimit() {
        return historyLimit;
    }

    public long getCooldownMillis() {
        return cooldownMillis;
    }
}

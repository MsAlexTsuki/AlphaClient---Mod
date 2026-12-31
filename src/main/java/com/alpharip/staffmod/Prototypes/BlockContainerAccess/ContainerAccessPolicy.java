package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessPolicy {
    private final boolean enabled, audit;
    private final ContainerAccessDecision fallback;
    private final int historyLimit;
    public ContainerAccessPolicy(boolean enabled, ContainerAccessDecision fallback, boolean audit, int limit) {
        this.enabled=enabled;
        this.fallback=fallback==null?ContainerAccessDecision.ALLOW:fallback;
        this.audit=audit;
        historyLimit=Math.max(1, limit);
    }
    public static ContainerAccessPolicy defaults() {
        return new ContainerAccessPolicy(true, ContainerAccessDecision.ALLOW, true, 500);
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
}

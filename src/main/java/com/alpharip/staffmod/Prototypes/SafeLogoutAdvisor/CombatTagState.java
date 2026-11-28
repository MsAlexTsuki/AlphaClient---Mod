package com.alpharip.staffmod.SafeLogoutAdvisor;
public final class CombatTagState {
    private final boolean active;
    private final long remainingMillis;
    private final long lastActivityAt;

    public CombatTagState(boolean active, long remainingMillis, long lastActivityAt) {
        this.active = active;
        this.remainingMillis = Math.max(0L, remainingMillis);
        this.lastActivityAt = lastActivityAt;
    }
    public boolean isActive() { return active; }
    public long getRemainingMillis() { return remainingMillis; }
    public long getLastActivityAt() { return lastActivityAt; }
}

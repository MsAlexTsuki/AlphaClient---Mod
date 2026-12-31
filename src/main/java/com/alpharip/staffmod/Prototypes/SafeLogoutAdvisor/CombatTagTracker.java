package com.alpharip.staffmod.SafeLogoutAdvisor;
/** Client-side estimate only. A real server combat-tag signal must be supplied by an approved adapter. */
public final class CombatTagTracker {
    private long lastCombatActivityAt = -1L;

    public synchronized void recordCombatActivity(long timestampMillis) {
        if (timestampMillis < 0L) throw new IllegalArgumentException("timestampMillis");
        lastCombatActivityAt = Math.max(lastCombatActivityAt, timestampMillis);
    }
    public synchronized CombatTagState snapshot(long nowMillis, long configuredDurationMillis) {
        if (nowMillis < 0L || configuredDurationMillis < 0L) throw new IllegalArgumentException("Invalid time");
        if (lastCombatActivityAt < 0L || configuredDurationMillis == 0L)
            return new CombatTagState(false, 0L, lastCombatActivityAt);
        long elapsed = Math.max(0L, nowMillis - lastCombatActivityAt);
        long remaining = Math.max(0L, configuredDurationMillis - elapsed);
        return new CombatTagState(remaining > 0L, remaining, lastCombatActivityAt);
    }
    public synchronized void reset() { lastCombatActivityAt = -1L; }
}

package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownTimer {
    private long startedAt;
    private long endsAt;
    private boolean active;

    public void start(long now, long durationMillis) {
        if (durationMillis <= 0L) throw new IllegalArgumentException("duration must be positive");
        startedAt = now;
        endsAt = now + durationMillis;
        active = true;
    }
    public void clear() { active = false; startedAt = 0L; endsAt = 0L; }
    public boolean isActive(long now) {
        if (active && now >= endsAt) clear();
        return active;
    }
    public long getRemaining(long now) {
        return isActive(now) ? Math.max(0L, endsAt - now) : 0L;
    }
    public long getDuration() { return active ? Math.max(0L, endsAt - startedAt) : 0L; }
    public long getStartedAt() { return startedAt; }
}

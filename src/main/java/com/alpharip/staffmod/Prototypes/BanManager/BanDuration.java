package com.alpharip.staffmod.Prototypes.BanManager;

/** Immutable duration value; permanent bans have no expiry timestamp. */
public final class BanDuration {
    private final boolean permanent;
    private final long seconds;
    private BanDuration(boolean permanent, long seconds) { this.permanent = permanent; this.seconds = seconds; }
    public static BanDuration permanent() { return new BanDuration(true, 0L); }
    public static BanDuration temporary(long seconds) {
        if (seconds <= 0L) throw new IllegalArgumentException("Temporary duration must be positive.");
        return new BanDuration(false, seconds);
    }
    public boolean isPermanent() { return permanent; }
    public long getSeconds() { return seconds; }
    public long expiryFrom(long createdAtMillis) {
        if (permanent) return -1L;
        if (createdAtMillis < 0L || seconds > (Long.MAX_VALUE - createdAtMillis) / 1000L) return -1L;
        return createdAtMillis + seconds * 1000L;
    }
}

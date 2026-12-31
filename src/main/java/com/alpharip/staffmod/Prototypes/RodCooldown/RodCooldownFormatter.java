package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownFormatter {
    private RodCooldownFormatter() { }
    public static String format(long millis, boolean showMilliseconds) {
        long safe = Math.max(0L, millis);
        if (showMilliseconds && safe < 10000L) return String.format(java.util.Locale.ROOT, "%.1fs", safe / 1000.0D);
        return (safe + 999L) / 1000L + "s";
    }
    public static String status(RodCooldownSnapshot snapshot, boolean showMilliseconds) {
        if (snapshot == null || snapshot.isReady()) return "READY";
        return "ROD: " + format(snapshot.getRemainingMillis(), showMilliseconds);
    }
}

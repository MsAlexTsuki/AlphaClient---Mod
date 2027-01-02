package com.alpharip.staffmod.chattimerhud;
/** Formats non-negative countdown durations without locale-dependent output. */
public final class ChatTimerHudFormatter {
    public String format(long remainingMillis, boolean showHours) {
        long seconds = Math.max(0L, remainingMillis) / 1000L;
        long hours = seconds / 3600L;
        long minutes = (seconds % 3600L) / 60L;
        long remainder = seconds % 60L;
        if (showHours || hours > 0L) {
            return two(hours) + ":" + two(minutes) + ":" + two(remainder);
        }
        return two(seconds / 60L) + ":" + two(remainder);
    }
    private String two(long value) {
        return value < 10L ? "0" + value : String.valueOf(value);
    }
}

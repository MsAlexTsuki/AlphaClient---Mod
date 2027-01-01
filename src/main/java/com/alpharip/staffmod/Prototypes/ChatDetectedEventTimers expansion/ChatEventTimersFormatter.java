package com.alpharip.staffmod.chateventtimersexpansion;

/** Formats remaining time without Minecraft rendering dependencies. */
public final class ChatEventTimersFormatter {
    public String format(long remainingMillis) {
        long seconds = Math.max(0L, remainingMillis) / 1000L;
        long hours = seconds / 3600L;
        long minutes = (seconds % 3600L) / 60L;
        long rest = seconds % 60L;
        if (hours > 0L) return two(hours) + ":" + two(minutes) + ":" + two(rest);
        return two(minutes) + ":" + two(rest);
    }

    public String format(ChatEventTimersTimer timer, long nowMillis) {
        if (timer == null) throw new IllegalArgumentException("timer cannot be null");
        if (timer.getEffectiveState(nowMillis) == ChatEventTimersState.PAUSED) {
            return "PAUSED " + format(timer.getRemainingMillis(nowMillis));
        }
        if (timer.isExpired(nowMillis)) return "EXPIRED";
        return format(timer.getRemainingMillis(nowMillis));
    }

    private static String two(long value) {
        return value < 10L ? "0" + value : String.valueOf(value);
    }
}

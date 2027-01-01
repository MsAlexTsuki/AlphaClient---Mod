package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.Locale;

/** Formats countdown labels without depending on Minecraft rendering classes. */
public final class ChatEventTimerFormatter {
    public String formatRemaining(long millis) {
        long seconds = Math.max(0L, millis) / 1000L;
        long hours = seconds / 3600L;
        long minutes = (seconds % 3600L) / 60L;
        long remainder = seconds % 60L;
        if (hours > 0L)
            return String.format(Locale.ROOT, "%d:%02d:%02d", hours, minutes, remainder);
        return String.format(Locale.ROOT, "%02d:%02d", minutes, remainder);
    }

    public String format(ChatEventTimer timer, long nowMillis) {
        if (timer == null) throw new IllegalArgumentException("timer cannot be null");
        return timer.getName() + ": " + formatRemaining(timer.getRemainingMillis(nowMillis));
    }
}

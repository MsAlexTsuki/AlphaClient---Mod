package com.alpharip.staffmod.absorptiontimer;

public final class AbsorptionTimerFormatter {
    public String format(long remainingMillis) {
        long seconds = Math.max(0L, remainingMillis) / 1000L;
        long hours = seconds / 3600L;
        long minutes = (seconds % 3600L) / 60L;
        long remainder = seconds % 60L;
        if (hours > 0L) {
            return String.format("%d:%02d:%02d", hours, minutes, remainder);
        }
        return String.format("%d:%02d", minutes, remainder);
    }
}
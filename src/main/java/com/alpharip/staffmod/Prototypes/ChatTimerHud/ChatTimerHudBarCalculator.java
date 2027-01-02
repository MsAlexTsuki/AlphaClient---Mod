package com.alpharip.staffmod.chattimerhud;
/** Calculates elapsed progress without depending on Minecraft rendering classes. */
public final class ChatTimerHudBarCalculator {
    public int progressPercent(ChatTimerHudTimerData timer, long remainingMillis) {
        if (timer == null || timer.getDurationMillis() <= 0L) return 100;
        long remaining = Math.min(timer.getDurationMillis(), Math.max(0L, remainingMillis));
        long elapsed = timer.getDurationMillis() - remaining;
        double ratio = (double) elapsed / (double) timer.getDurationMillis();
        return Math.max(0, Math.min(100, (int) Math.round(ratio * 100.0D)));
    }
}

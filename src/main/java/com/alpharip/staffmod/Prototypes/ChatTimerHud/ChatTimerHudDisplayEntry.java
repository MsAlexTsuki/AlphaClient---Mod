package com.alpharip.staffmod.chattimerhud;
/** Fully calculated row for a future HUD renderer. */
public final class ChatTimerHudDisplayEntry {
    private final ChatTimerHudTimerData timer;
    private final long remainingMillis;
    private final ChatTimerHudTimerState effectiveState;
    private final boolean warning;
    private final String formattedRemaining;
    private final int progressPercent;
    public ChatTimerHudDisplayEntry(ChatTimerHudTimerData timer, long remainingMillis,
            ChatTimerHudTimerState effectiveState, boolean warning,
            String formattedRemaining, int progressPercent) {
        if (timer == null || remainingMillis < 0L || effectiveState == null
                || formattedRemaining == null || progressPercent < 0 || progressPercent > 100) {
            throw new IllegalArgumentException("Invalid display entry");
        }
        this.timer = timer;
        this.remainingMillis = remainingMillis;
        this.effectiveState = effectiveState;
        this.warning = warning;
        this.formattedRemaining = formattedRemaining;
        this.progressPercent = progressPercent;
    }
    public ChatTimerHudTimerData getTimer() { return timer; }
    public long getRemainingMillis() { return remainingMillis; }
    public ChatTimerHudTimerState getEffectiveState() { return effectiveState; }
    public boolean isWarning() { return warning; }
    public String getFormattedRemaining() { return formattedRemaining; }
    public int getProgressPercent() { return progressPercent; }
}

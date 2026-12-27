package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownConfig {
    private long cooldownMillis = 5000L;
    private boolean hudEnabled = true;
    private boolean showMilliseconds = true;
    private int historyLimit = 25;

    public long getCooldownMillis() { return cooldownMillis; }
    public void setCooldownMillis(long value) {
        if (value < 250L || value > 60000L) throw new IllegalArgumentException("cooldown must be 250-60000 ms");
        cooldownMillis = value;
    }
    public boolean isHudEnabled() { return hudEnabled; }
    public void setHudEnabled(boolean value) { hudEnabled = value; }
    public boolean isShowMilliseconds() { return showMilliseconds; }
    public void setShowMilliseconds(boolean value) { showMilliseconds = value; }
    public int getHistoryLimit() { return historyLimit; }
    public void setHistoryLimit(int value) {
        if (value < 1 || value > 250) throw new IllegalArgumentException("history limit must be 1-250");
        historyLimit = value;
    }
}

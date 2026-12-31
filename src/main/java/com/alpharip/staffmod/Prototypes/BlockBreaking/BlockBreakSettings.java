package com.alpharip.staffmod.Prototypes.BlockBreaking;

/** Mutable in-process policy settings. */
public final class BlockBreakSettings {
    private boolean enabled = true;
    private boolean defaultAllow = true;
    private boolean recordAllowed = true;
    private boolean recordBlocked = true;
    private int historyLimit = 2000;
    private long cooldownMillis;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isDefaultAllow() {
        return defaultAllow;
    }

    public void setDefaultAllow(boolean defaultAllow) {
        this.defaultAllow = defaultAllow;
    }

    public boolean recordAllowed() {
        return recordAllowed;
    }

    public void setRecordAllowed(boolean recordAllowed) {
        this.recordAllowed = recordAllowed;
    }

    public boolean recordBlocked() {
        return recordBlocked;
    }

    public void setRecordBlocked(boolean recordBlocked) {
        this.recordBlocked = recordBlocked;
    }

    public int getHistoryLimit() {
        return historyLimit;
    }

    public void setHistoryLimit(int historyLimit) {
        this.historyLimit = Math.max(1, historyLimit);
    }

    public long getCooldownMillis() {
        return cooldownMillis;
    }

    public void setCooldownMillis(long cooldownMillis) {
        if (cooldownMillis < 0L) {
            throw new IllegalArgumentException("Cooldown cannot be negative.");
        }
        this.cooldownMillis = cooldownMillis;
    }
}

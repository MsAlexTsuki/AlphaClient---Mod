package com.alpharip.staffmod.Prototypes.BlockAttacks;

/** Mutable in-process settings for attack restrictions and bounded audit history. */
public final class AttackRestrictionSettings {
    private boolean enabled = true;
    private boolean defaultAllow = true;
    private boolean recordAllowed = true;
    private boolean recordBlocked = true;
    private int maxRecords = 1000;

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

    public boolean isRecordAllowed() {
        return recordAllowed;
    }

    public void setRecordAllowed(boolean recordAllowed) {
        this.recordAllowed = recordAllowed;
    }

    public boolean isRecordBlocked() {
        return recordBlocked;
    }

    public void setRecordBlocked(boolean recordBlocked) {
        this.recordBlocked = recordBlocked;
    }

    public int getMaxRecords() {
        return maxRecords;
    }

    public void setMaxRecords(int maxRecords) {
        this.maxRecords = Math.max(1, maxRecords);
    }
}

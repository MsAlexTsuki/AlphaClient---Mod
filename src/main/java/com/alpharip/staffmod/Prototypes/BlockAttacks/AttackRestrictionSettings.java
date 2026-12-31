package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class AttackRestrictionSettings {
    private boolean enabled=true, defaultAllow=true, recordAllowed=true, recordBlocked=true;
    private int maxRecords=1000;
    public boolean isEnabled() {
        return enabled;
    }
    public void setEnabled(boolean v) {
        enabled=v;
    }
    public boolean isDefaultAllow() {
        return defaultAllow;
    }
    public void setDefaultAllow(boolean v) {
        defaultAllow=v;
    }
    public boolean isRecordAllowed() {
        return recordAllowed;
    }
    public void setRecordAllowed(boolean v) {
        recordAllowed=v;
    }
    public boolean isRecordBlocked() {
        return recordBlocked;
    }
    public void setRecordBlocked(boolean v) {
        recordBlocked=v;
    }
    public int getMaxRecords() {
        return maxRecords;
    }
    public void setMaxRecords(int v) {
        maxRecords=Math.max(1, v);
    }
}

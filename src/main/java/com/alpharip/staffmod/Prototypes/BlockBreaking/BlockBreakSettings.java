package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class BlockBreakSettings {
    private boolean enabled=true, defaultAllow=true, recordAllowed=true, recordBlocked=true;
    private int historyLimit=2000;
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
    public boolean recordAllowed() {
        return recordAllowed;
    }
    public void setRecordAllowed(boolean v) {
        recordAllowed=v;
    }
    public boolean recordBlocked() {
        return recordBlocked;
    }
    public void setRecordBlocked(boolean v) {
        recordBlocked=v;
    }
    public int getHistoryLimit() {
        return historyLimit;
    }
    public void setHistoryLimit(int v) {
        historyLimit=Math.max(1, v);
    }
}

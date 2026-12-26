package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

public final class PearlAlertConfig {
    private boolean alertsEnabled = true;
    private boolean ignoreFriends = true;
    private long duplicateWindowMillis = 1800L;
    private int historyLimit = 50;
    public boolean isAlertsEnabled() { return alertsEnabled; }
    public void setAlertsEnabled(boolean value) { alertsEnabled = value; }
    public boolean isIgnoreFriends() { return ignoreFriends; }
    public void setIgnoreFriends(boolean value) { ignoreFriends = value; }
    public long getDuplicateWindowMillis() { return duplicateWindowMillis; }
    public void setDuplicateWindowMillis(long value) { duplicateWindowMillis = Math.max(0L, value); }
    public int getHistoryLimit() { return historyLimit; }
    public void setHistoryLimit(int value) { historyLimit = Math.max(1, Math.min(500, value)); }
}

package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

public final class UtilitySettings {
    private final boolean enabled;
    private final int historyLimit;
    public UtilitySettings(boolean enabled, int historyLimit) {
        if (historyLimit < 1 || historyLimit > 5000) throw new IllegalArgumentException("historyLimit must be 1..5000");
        this.enabled = enabled; this.historyLimit = historyLimit;
    }
    public static UtilitySettings defaults() { return new UtilitySettings(true, 250); }
    public boolean isEnabled() { return enabled; }
    public int getHistoryLimit() { return historyLimit; }
}

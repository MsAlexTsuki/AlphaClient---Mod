package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

/** Immutable local display and history settings. */
public final class CalcSettings {
    private final boolean enabled; private final boolean keepHistory; private final int historyLimit;
    public CalcSettings(boolean enabled, boolean keepHistory, int historyLimit) {
        if (historyLimit < 1 || historyLimit > 1000) throw new IllegalArgumentException("History limit must be 1-1000.");
        this.enabled = enabled; this.keepHistory = keepHistory; this.historyLimit = historyLimit;
    }
    public static CalcSettings defaults() { return new CalcSettings(true, true, 100); }
    public boolean isEnabled() { return enabled; }
    public boolean isKeepHistory() { return keepHistory; }
    public int getHistoryLimit() { return historyLimit; }
}
package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

public final class MonitorSettings {
    private final int historyLimit;
    private final long sampleIntervalMillis;
    private final boolean collectDiskMetrics;
    public MonitorSettings(int historyLimit, long sampleIntervalMillis, boolean collectDiskMetrics) {
        if (historyLimit < 1 || historyLimit > 10000) throw new IllegalArgumentException("historyLimit must be 1..10000");
        if (sampleIntervalMillis < 250L || sampleIntervalMillis > 3600000L)
            throw new IllegalArgumentException("sampleIntervalMillis must be 250..3600000");
        this.historyLimit = historyLimit; this.sampleIntervalMillis = sampleIntervalMillis;
        this.collectDiskMetrics = collectDiskMetrics;
    }
    public static MonitorSettings defaults() { return new MonitorSettings(300, 5000L, true); }
    public int getHistoryLimit() { return historyLimit; }
    public long getSampleIntervalMillis() { return sampleIntervalMillis; }
    public boolean isCollectDiskMetrics() { return collectDiskMetrics; }
}

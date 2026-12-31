package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

public enum MetricType {
    HEAP_USED_BYTES("Heap used", "bytes"),
    HEAP_MAX_BYTES("Heap maximum", "bytes"),
    NON_HEAP_USED_BYTES("Non-heap used", "bytes"),
    JVM_UPTIME_MILLIS("JVM uptime", "ms"),
    AVAILABLE_PROCESSORS("Available processors", "count"),
    THREAD_COUNT("Live threads", "count"),
    DAEMON_THREAD_COUNT("Daemon threads", "count"),
    GC_COLLECTION_COUNT("Garbage collections", "count"),
    GC_COLLECTION_TIME_MILLIS("Garbage collection time", "ms"),
    PROCESS_CPU_LOAD("Process CPU load", "ratio"),
    SYSTEM_CPU_LOAD("System CPU load", "ratio"),
    SYSTEM_MEMORY_TOTAL_BYTES("System memory total", "bytes"),
    SYSTEM_MEMORY_FREE_BYTES("System memory free", "bytes"),
    DISK_TOTAL_BYTES("Working-directory disk total", "bytes"),
    DISK_FREE_BYTES("Working-directory disk free", "bytes");

    private final String label, unit;
    MetricType(String label, String unit) { this.label = label; this.unit = unit; }
    public String getLabel() { return label; }
    public String getUnit() { return unit; }
}

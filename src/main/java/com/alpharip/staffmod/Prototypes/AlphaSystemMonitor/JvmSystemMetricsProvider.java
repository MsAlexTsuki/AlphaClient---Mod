package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.io.File;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.lang.management.ThreadMXBean;
import java.nio.file.FileStore;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/** Collects JVM metrics and best-effort host metrics using Java runtime APIs. */
public final class JvmSystemMetricsProvider implements SystemMetricsProvider {
    private final boolean collectDiskMetrics;
    public JvmSystemMetricsProvider() { this(true); }
    public JvmSystemMetricsProvider(boolean collectDiskMetrics) { this.collectDiskMetrics = collectDiskMetrics; }
    public MetricSnapshot collect() {
        List<MetricValue> values = new ArrayList<MetricValue>();
        Runtime runtime = Runtime.getRuntime();
        MemoryMXBean memory = ManagementFactory.getMemoryMXBean();
        MemoryUsage heap = memory.getHeapMemoryUsage();
        MemoryUsage nonHeap = memory.getNonHeapMemoryUsage();
        add(values, MetricType.HEAP_USED_BYTES, heap.getUsed());
        add(values, MetricType.HEAP_MAX_BYTES, heap.getMax());
        add(values, MetricType.NON_HEAP_USED_BYTES, nonHeap.getUsed());
        add(values, MetricType.JVM_UPTIME_MILLIS, ManagementFactory.getRuntimeMXBean().getUptime());
        add(values, MetricType.AVAILABLE_PROCESSORS, runtime.availableProcessors());
        ThreadMXBean threads = ManagementFactory.getThreadMXBean();
        add(values, MetricType.THREAD_COUNT, threads.getThreadCount());
        add(values, MetricType.DAEMON_THREAD_COUNT, threads.getDaemonThreadCount());
        long gcCount = 0L, gcTime = 0L;
        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans()) {
            if (gc.getCollectionCount() >= 0L) gcCount += gc.getCollectionCount();
            if (gc.getCollectionTime() >= 0L) gcTime += gc.getCollectionTime();
        }
        add(values, MetricType.GC_COLLECTION_COUNT, gcCount);
        add(values, MetricType.GC_COLLECTION_TIME_MILLIS, gcTime);
        addOptional(values, MetricType.PROCESS_CPU_LOAD, OperatingSystemMetrics.read("getProcessCpuLoad"));
        addOptional(values, MetricType.SYSTEM_CPU_LOAD, OperatingSystemMetrics.read("getSystemCpuLoad"));
        addOptional(values, MetricType.SYSTEM_MEMORY_TOTAL_BYTES, OperatingSystemMetrics.read("getTotalPhysicalMemorySize"));
        addOptional(values, MetricType.SYSTEM_MEMORY_FREE_BYTES, OperatingSystemMetrics.read("getFreePhysicalMemorySize"));
        if (collectDiskMetrics) addDiskMetrics(values);
        Properties p = System.getProperties();
        SystemIdentity identity = new SystemIdentity(p.getProperty("os.name"), p.getProperty("os.arch"),
                p.getProperty("java.version"), p.getProperty("java.vendor"));
        return new MetricSnapshot(System.currentTimeMillis(), identity, values);
    }
    private static void add(List<MetricValue> values, MetricType type, double value) {
        if (value >= 0.0d) values.add(new MetricValue(type, value));
    }
    private static void addOptional(List<MetricValue> values, MetricType type, Double value) {
        if (value != null && value.doubleValue() >= 0.0d) add(values, type, value.doubleValue());
    }
    private static void addDiskMetrics(List<MetricValue> values) {
        try {
            FileStore store = Files.getFileStore(Paths.get(new File(".").getAbsolutePath()));
            add(values, MetricType.DISK_TOTAL_BYTES, store.getTotalSpace());
            add(values, MetricType.DISK_FREE_BYTES, store.getUsableSpace());
        } catch (Exception ignored) { /* Disk metrics are optional on restricted filesystems. */ }
    }
}

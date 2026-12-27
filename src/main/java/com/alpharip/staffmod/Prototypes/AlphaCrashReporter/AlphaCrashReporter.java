package com.alpharip.staffmod.AlphaCrashReporter;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.client.gui.GuiScreen;

/**
 * Standalone entry point for the local crash reporter prototype.
 * No automatic client registration or exception-handler installation occurs.
 */
public final class AlphaCrashReporter {
    public static final String FEATURE_NAME = "Alpha Crash Reporter";

    // Compatibility with the original staffops/ideas foundation API.
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();

    private final CrashReporterConfig config;
    private final CrashReportManager manager;
    private final CrashAnalyzer analyzer = new CrashAnalyzer(new CrashFixCatalog());
    private final CrashDetector detector;
    private final CrashExportService exporter;

    private AlphaCrashReporter(File dir, CrashReporterConfig cfg) {
        config = cfg == null ? new CrashReporterConfig() : cfg;
        manager = new CrashReportManager(
                new FileCrashReportRepository(dir, new CrashReportCodec()), config);
        detector = new CrashDetector(manager, config);
        exporter = new CrashExportService(config.getExportDirectory());
    }

    public static AlphaCrashReporter open(File dir, CrashReporterConfig cfg) {
        if (dir == null) {
            throw new IllegalArgumentException("Report directory is required.");
        }
        return new AlphaCrashReporter(dir, cfg);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void addRecord(String record) {
        if (record != null) {
            records.add(record);
        }
    }

    public List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }

    public void clearRecords() {
        records.clear();
    }

    public void setVersions(String client, String minecraft, String forge) {
        detector.setVersions(client, minecraft, forge);
    }

    public CrashReport capture(Throwable throwable, CrashSource source, String module) {
        if (!enabled) {
            return null;
        }
        return detector.capture(throwable, source, module, CrashEnvironment.capture());
    }

    public CrashReporterConfig getConfig() {
        return config;
    }

    public CrashReportManager getReportManager() {
        return manager;
    }

    public CrashAnalyzer getAnalyzer() {
        return analyzer;
    }

    public CrashDetector getDetector() {
        return detector;
    }

    public CrashExportService getExportService() {
        return exporter;
    }

    public void openScreen(GuiScreen parent) {
        net.minecraft.client.Minecraft.getMinecraft().displayGuiScreen(
                new CrashReporterScreen(parent, manager, analyzer, exporter));
    }
}

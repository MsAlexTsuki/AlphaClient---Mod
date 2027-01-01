package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Standalone update-checking prototype. No endpoint is contacted until explicitly configured and invoked. */
public final class AlphaUpdateChecker {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final UpdateCheckerService service;
    public AlphaUpdateChecker() { this(new UpdateCheckerService(new UpdateManifestClient(new UrlConnectionManifestTransport()))); }
    public AlphaUpdateChecker(UpdateCheckerService service) {
        if (service == null) throw new IllegalArgumentException("service is required");
        this.service = service;
    }
    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean enabled) { this.enabled = enabled; }
    public synchronized void addRecord(String record) { if (record != null) records.add(record); }
    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }
    public synchronized void clearRecords() { records.clear(); }
    public UpdateCheckerService getService() { return service; }
    public UpdateCheckResult check(UpdateCheckRequest request) {
        synchronized (this) { if (!enabled) return UpdateCheckResult.disabled(); }
        UpdateCheckResult result = service.check(request);
        synchronized (this) { records.add(result.toRecord()); }
        return result;
    }
}

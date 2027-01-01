package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Compatibility facade preserving the original idea API. */
public final class CalibrationSessionMode {
    public static final String NAME = "Calibration Session Mode";
    public static final String CATEGORY = "Senior Staff";
    public static final String STATUS = "NEW";
    public static final String PURPOSE = "Runs structured reviewer calibration sessions against shared sample cases.";
    public static final boolean REQUIRES_SUPABASE = true;
    public static final boolean REQUIRES_SERVER_SUPPORT = false;
    private final Map<String, Map<String, String>> records = new LinkedHashMap<String, Map<String, String>>();
    private final CalibrationSessionService service;

    public CalibrationSessionMode() {
        this(new CalibrationSessionService(new InMemoryCalibrationSessionRepository(),
                CalibrationSessionSettings.defaults()));
    }
    public CalibrationSessionMode(CalibrationSessionService service) {
        if (service == null) throw new IllegalArgumentException("service is required");
        this.service = service;
    }
    public synchronized void put(String id, Map<String, String> fields) {
        if (id == null || id.trim().isEmpty() || fields == null)
            throw new IllegalArgumentException("id and fields required");
        records.put(id.trim(), Collections.unmodifiableMap(new LinkedHashMap<String, String>(fields)));
    }
    public synchronized Map<String, String> get(String id) { return records.get(id); }
    public synchronized boolean remove(String id) { return records.remove(id) != null; }
    public synchronized Map<String, Map<String, String>> snapshot() {
        return Collections.unmodifiableMap(new LinkedHashMap<String, Map<String, String>>(records));
    }
    public CalibrationSessionService getService() { return service; }
}
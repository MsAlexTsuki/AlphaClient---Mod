package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.config.SocialClientSettings;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.service.SocialNetworkClientService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Standalone social-service client foundation.
 * Preserves the original idea API; this prototype does not perform network I/O.
 */
public final class AlphaSocialNetworkClient {
    public static final String FEATURE_NAME = "Alpha Social Network Client";
    public static final String DESCRIPTION = "Stores social-service connection state and queued requests; no network transport is included.";

    private boolean enabled = true;
    private final Map<String, String> options = new LinkedHashMap<String, String>();
    private final List<String> records = new ArrayList<String>();

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean value) { enabled = value; }

    public synchronized void setOption(String key, String value) {
        if (key == null || key.trim().isEmpty()) return;
        if (value == null) options.remove(key);
        else options.put(key, value);
    }

    public synchronized String getOption(String key, String fallback) {
        String value = options.get(key);
        return value == null ? fallback : value;
    }

    public synchronized Map<String, String> getOptions() {
        return Collections.unmodifiableMap(new LinkedHashMap<String, String>(options));
    }

    public synchronized void record(String value) {
        if (value != null) records.add(value);
    }

    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }

    public synchronized List<String> searchRecords(String query) {
        List<String> result = new ArrayList<String>();
        if (query == null || query.trim().isEmpty()) return getRecords();
        String normalized = query.toLowerCase(java.util.Locale.ROOT);
        for (String value : records) {
            if (value.toLowerCase(java.util.Locale.ROOT).contains(normalized)) result.add(value);
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized void clearRecords() { records.clear(); }

    public SocialNetworkClientService createLocalService(SocialClientSettings settings) {
        return new SocialNetworkClientService(settings == null ? SocialClientSettings.defaults() : settings);
    }
}

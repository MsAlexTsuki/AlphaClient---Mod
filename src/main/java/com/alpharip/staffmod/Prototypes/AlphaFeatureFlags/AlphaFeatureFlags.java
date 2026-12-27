package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Local feature-flag prototype facade; preserves the original idea API. */
public class AlphaFeatureFlags {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final FeatureFlagRegistry registry = new FeatureFlagRegistry();
    private final FeatureFlagService service = new FeatureFlagService(registry);

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public void addRecord(String record) { if (record != null) records.add(record); }
    public List<String> getRecords() { return Collections.unmodifiableList(new ArrayList<String>(records)); }
    public void clearRecords() { records.clear(); }
    public FeatureFlagRegistry getRegistry() { return registry; }
    public FeatureFlagService getService() { return service; }
}

package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class InMemoryFeatureFlagStorage implements FeatureFlagStorage {
    private final Map<String,Boolean> values=new LinkedHashMap<String,Boolean>();
    public synchronized Map<String,Boolean> loadOverrides(){return Collections.unmodifiableMap(new LinkedHashMap<String,Boolean>(values));}
    public synchronized void saveOverrides(Map<String,Boolean> overrides){values.clear();if(overrides!=null)values.putAll(overrides);}
}

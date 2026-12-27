package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class FeatureFlagPresetCatalog {
    private final Map<String,FeatureFlagPreset> presets=new LinkedHashMap<String,FeatureFlagPreset>();
    public synchronized void add(FeatureFlagPreset preset){if(preset==null)throw new IllegalArgumentException("preset required");presets.put(preset.getName().toLowerCase(java.util.Locale.ROOT),preset);}
    public synchronized FeatureFlagPreset get(String name){return name==null?null:presets.get(name.toLowerCase(java.util.Locale.ROOT));}
    public synchronized Collection<FeatureFlagPreset> all(){return Collections.unmodifiableList(new java.util.ArrayList<FeatureFlagPreset>(presets.values()));}
}

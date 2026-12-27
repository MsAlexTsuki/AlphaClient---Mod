package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Applies local overrides; deliberately contains no rank or permission logic. */
public final class FeatureFlagService {
    private final FeatureFlagRegistry registry;
    private final Map<String,Boolean> overrides=new LinkedHashMap<String,Boolean>();
    private final FeatureFlagAuditLog audit=new FeatureFlagAuditLog(250);
    public FeatureFlagService(FeatureFlagRegistry registry){if(registry==null)throw new IllegalArgumentException("registry required");this.registry=registry;}
    public synchronized boolean isEnabled(String key){FeatureFlag f=registry.get(key);if(f==null)return false;Boolean value=overrides.get(key);return value==null?f.isDefaultEnabled():value.booleanValue();}
    public synchronized boolean setEnabled(String key,boolean enabled,String actor,String reason){if(!registry.contains(key))return false;overrides.put(key,enabled);audit.add(new FeatureFlagAuditEntry(key,enabled,actor,reason,System.currentTimeMillis()));return true;}
    public synchronized boolean reset(String key,String actor){if(!registry.contains(key))return false;overrides.remove(key);audit.add(new FeatureFlagAuditEntry(key,registry.get(key).isDefaultEnabled(),actor,"Reset to default",System.currentTimeMillis()));return true;}
    public synchronized boolean isOverridden(String key){return overrides.containsKey(key);}
    public synchronized Map<String,Boolean> getOverrides(){return Collections.unmodifiableMap(new LinkedHashMap<String,Boolean>(overrides));}
    public synchronized void load(FeatureFlagStorage storage){if(storage==null)throw new IllegalArgumentException("storage required");overrides.clear();for(Map.Entry<String,Boolean> e:storage.loadOverrides().entrySet())if(registry.contains(e.getKey())&&e.getValue()!=null)overrides.put(e.getKey(),e.getValue());}
    public synchronized void save(FeatureFlagStorage storage){if(storage==null)throw new IllegalArgumentException("storage required");storage.saveOverrides(getOverrides());}
    public FeatureFlagAuditLog getAuditLog(){return audit;}
    public synchronized boolean applyPreset(FeatureFlagPreset preset,String actor){if(preset==null)return false;for(Map.Entry<String,Boolean> e:preset.getValues().entrySet())if(registry.contains(e.getKey()))setEnabled(e.getKey(),e.getValue().booleanValue(),actor,"Preset: "+preset.getName());return true;}
}

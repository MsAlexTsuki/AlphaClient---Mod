package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** In-memory definition registry. Duplicate keys are rejected. */
public final class FeatureFlagRegistry {
    private final Map<String,FeatureFlag> flags=new LinkedHashMap<String,FeatureFlag>();
    public synchronized void register(FeatureFlag flag){
        if(flag==null) throw new IllegalArgumentException("flag is required");
        if(flags.containsKey(flag.getKey())) throw new IllegalArgumentException("duplicate flag: "+flag.getKey());
        flags.put(flag.getKey(),flag);
    }
    public synchronized FeatureFlag get(String key){return flags.get(key);}
    public synchronized boolean contains(String key){return flags.containsKey(key);}
    public synchronized Collection<FeatureFlag> all(){return Collections.unmodifiableList(new java.util.ArrayList<FeatureFlag>(flags.values()));}
    public synchronized int size(){return flags.size();}
}

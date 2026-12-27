package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Evaluation context supplied by a caller; it does not resolve ranks or permissions. */
public final class FeatureFlagContext {
    private final Map<String,String> attributes;
    public FeatureFlagContext(Map<String,String> attributes){
        this.attributes=attributes==null?Collections.<String,String>emptyMap():
            Collections.unmodifiableMap(new LinkedHashMap<String,String>(attributes));
    }
    public Map<String,String> getAttributes(){return attributes;}
}

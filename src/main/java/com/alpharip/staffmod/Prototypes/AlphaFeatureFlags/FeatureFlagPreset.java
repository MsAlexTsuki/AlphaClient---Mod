package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class FeatureFlagPreset {
    private final String name,description; private final Map<String,Boolean> values;
    public FeatureFlagPreset(String name,String description,Map<String,Boolean> values){
        this.name=FeatureFlagValidator.requireText(name,"name");this.description=description==null?"":description;
        this.values=Collections.unmodifiableMap(new LinkedHashMap<String,Boolean>(values==null?Collections.<String,Boolean>emptyMap():values));
    }
    public String getName(){return name;} public String getDescription(){return description;} public Map<String,Boolean> getValues(){return values;}
}

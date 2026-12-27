package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

import java.util.Collections;import java.util.LinkedHashMap;import java.util.Map;
public final class ControlCenterPreset {
    private final String id,name,description;private final Map<String,Boolean> states;
    public ControlCenterPreset(String id,String name,String description,Map<String,Boolean> states){
        if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("Preset ID is required.");
        this.id=id;this.name=name==null?id:name;this.description=description==null?"":description;
        this.states=Collections.unmodifiableMap(new LinkedHashMap<String,Boolean>(states==null?Collections.<String,Boolean>emptyMap():states));
    }
    public String getId(){return id;}public String getName(){return name;}public String getDescription(){return description;}
    public Map<String,Boolean> getStates(){return states;}
}

package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

import java.util.Collection;import java.util.Collections;import java.util.LinkedHashMap;import java.util.Map;
public class ControlCenterPresetRegistry {
    private final Map<String,ControlCenterPreset> presets=new LinkedHashMap<String,ControlCenterPreset>();
    public synchronized void save(ControlCenterPreset preset){if(preset==null)throw new IllegalArgumentException("Preset required.");presets.put(preset.getId(),preset);}
    public synchronized ControlCenterPreset get(String id){return presets.get(id);}
    public synchronized boolean remove(String id){return presets.remove(id)!=null;}
    public synchronized Collection<ControlCenterPreset> all(){return Collections.unmodifiableList(new java.util.ArrayList<ControlCenterPreset>(presets.values()));}
}

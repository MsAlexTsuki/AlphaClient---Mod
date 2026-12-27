package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class MediaMetadata {
 private final Map<String,String> values;
 public MediaMetadata(Map<String,String> source){Map<String,String> copy=new LinkedHashMap<String,String>();if(source!=null)for(Map.Entry<String,String> e:source.entrySet())if(e.getKey()!=null&&e.getValue()!=null)copy.put(e.getKey().trim(),e.getValue().trim());values=Collections.unmodifiableMap(copy);}
 public String get(String key){return values.get(key);}public Map<String,String> asMap(){return values;}
}

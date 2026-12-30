package com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
/** Immutable normalized copy of supplied context attributes. */
public final class ContextSnapshot {
 private final Map<String,String> attributes;
 public ContextSnapshot(Map<String,String> source){
  Map<String,String> copy=new LinkedHashMap<String,String>();
  if(source!=null)for(Map.Entry<String,String> e:source.entrySet())if(e.getKey()!=null&&!e.getKey().trim().isEmpty()&&e.getValue()!=null)copy.put(e.getKey().trim(),e.getValue());
  attributes=Collections.unmodifiableMap(copy);
 }
 public Map<String,String> getAttributes(){return attributes;}
 public String get(String key){return key==null?null:attributes.get(key.trim());}
 public boolean contains(String key){return key!=null&&attributes.containsKey(key.trim());}
 public int size(){return attributes.size();}
}

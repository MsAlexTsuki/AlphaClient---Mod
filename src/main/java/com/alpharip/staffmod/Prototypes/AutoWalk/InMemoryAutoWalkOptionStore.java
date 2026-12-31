package com.alpharip.staffmod.autowalk;

import java.util.*; public final class InMemoryAutoWalkOptionStore implements AutoWalkOptionStore {
 private final Map<String,String> values=new LinkedHashMap<String,String>();
 public synchronized void put(String key,String value){if(key==null||key.trim().isEmpty())return;if(value==null)values.remove(key);else values.put(key,value);}
 public synchronized String get(String key){return values.get(key);} public synchronized Map<String,String> snapshot(){return Collections.unmodifiableMap(new LinkedHashMap<String,String>(values));}
}

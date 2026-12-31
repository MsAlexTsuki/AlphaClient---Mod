package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
import java.util.Collections;import java.util.LinkedHashMap;import java.util.Map;
/** Immutable ordered copy of the enabled state and key/value entries. */
public final class PacketCounterSnapshot {
 private final boolean enabled;private final Map<String,String> entries;
 public PacketCounterSnapshot(boolean enabled,Map<String,String> entries){this.enabled=enabled;this.entries=Collections.unmodifiableMap(new LinkedHashMap<String,String>(entries==null?Collections.<String,String>emptyMap():entries));}
 public boolean isEnabled(){return enabled;}public Map<String,String> getEntries(){return entries;}public int size(){return entries.size();}public boolean isEmpty(){return entries.isEmpty();}
}
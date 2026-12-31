package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
import java.util.Collections;import java.util.LinkedHashMap;import java.util.Map;
/** Immutable comparison of two snapshots: added, removed and changed keys. */
public final class PacketCounterDiff {
 private final Map<String,String> added,removed,changed;
 public PacketCounterDiff(Map<String,String> added,Map<String,String> removed,Map<String,String> changed){this.added=Collections.unmodifiableMap(new LinkedHashMap<String,String>(added));this.removed=Collections.unmodifiableMap(new LinkedHashMap<String,String>(removed));this.changed=Collections.unmodifiableMap(new LinkedHashMap<String,String>(changed));}
 public Map<String,String> getAdded(){return added;}public Map<String,String> getRemoved(){return removed;}public Map<String,String> getChanged(){return changed;}public boolean isEmpty(){return added.isEmpty()&&removed.isEmpty()&&changed.isEmpty();}
}
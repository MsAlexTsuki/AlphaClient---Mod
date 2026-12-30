package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
import java.util.LinkedHashMap;import java.util.Map;
/** Compares snapshots by key and value; preserves order from the relevant input snapshot. */
public final class PacketCounterComparator {
 public PacketCounterDiff compare(PacketCounterSnapshot before,PacketCounterSnapshot after){if(before==null||after==null)throw new IllegalArgumentException("Both snapshots are required.");Map<String,String> added=new LinkedHashMap<String,String>(),removed=new LinkedHashMap<String,String>(),changed=new LinkedHashMap<String,String>();
 for(Map.Entry<String,String> e:after.getEntries().entrySet()){if(!before.getEntries().containsKey(e.getKey()))added.put(e.getKey(),e.getValue());else if(!java.util.Objects.equals(before.getEntries().get(e.getKey()),e.getValue()))changed.put(e.getKey(),e.getValue());}
 for(Map.Entry<String,String> e:before.getEntries().entrySet())if(!after.getEntries().containsKey(e.getKey()))removed.put(e.getKey(),e.getValue());return new PacketCounterDiff(added,removed,changed);}
}
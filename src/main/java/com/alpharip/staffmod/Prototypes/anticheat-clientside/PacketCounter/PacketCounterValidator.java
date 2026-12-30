package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
import java.util.ArrayList;import java.util.List;import java.util.Map;
/** Validates analysis snapshots and limits without modifying their contents. */
public final class PacketCounterValidator {
 public PacketCounterValidation validate(PacketCounterSnapshot snapshot,PacketCounterSettings settings){List<String> issues=new ArrayList<String>();if(snapshot==null)issues.add("Snapshot is missing.");if(settings==null)issues.add("Settings are missing.");if(snapshot==null||settings==null)return new PacketCounterValidation(issues);
 if(settings.getMaximumEntries()<=0)issues.add("Maximum entry count must be positive.");if(settings.getMaximumEntries()>0&&snapshot.size()>settings.getMaximumEntries())issues.add("Snapshot exceeds the configured analysis limit.");
 int i=0;for(Map.Entry<String,String> e:snapshot.getEntries().entrySet()){if(e.getKey()==null||e.getKey().trim().isEmpty())issues.add("Entry "+i+" has a blank key.");if(e.getValue()==null)issues.add("Entry "+i+" has a null value.");i++;}return new PacketCounterValidation(issues);}
}
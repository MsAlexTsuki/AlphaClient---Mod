package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
import java.util.ArrayList;import java.util.List;
/** Validates analysis inputs without mutating the recorded observations. */
public final class PacketBurstValidator {
 public PacketBurstValidation validate(PacketBurstSnapshot snapshot,PacketBurstSettings settings){List<String> issues=new ArrayList<String>();
 if(snapshot==null)issues.add("Snapshot is missing.");if(settings==null)issues.add("Settings are missing.");if(snapshot==null||settings==null)return new PacketBurstValidation(issues);
 if(settings.getThreshold()<0)issues.add("Threshold must be non-negative.");if(settings.getMaximumWindows()<=0)issues.add("Maximum window count must be positive.");
 if(settings.getMaximumWindows()>0&&snapshot.size()>settings.getMaximumWindows())issues.add("Snapshot exceeds the configured analysis limit.");
 for(int i=0;i<snapshot.size();i++){Integer count=snapshot.getCounts().get(i);if(count==null||count.intValue()<0)issues.add("Window "+i+" contains a null or negative packet count.");}
 return new PacketBurstValidation(issues);}
}
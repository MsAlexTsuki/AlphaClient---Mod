package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Validates externally constructed snapshots and analysis limits. */
public final class PacketOrderValidator {
 public PacketOrderValidation validate(PacketOrderSnapshot snapshot,PacketOrderSettings settings){List<String> issues=new ArrayList<String>();if(snapshot==null)issues.add("Snapshot is missing.");if(settings==null)issues.add("Settings are missing.");if(snapshot==null||settings==null)return new PacketOrderValidation(issues);if(settings.getMaximumSequences()<=0)issues.add("Maximum sequence count must be positive.");if(settings.getMaximumSequences()>0&&snapshot.size()>settings.getMaximumSequences())issues.add("Snapshot exceeds configured analysis limit.");int i=0;for(Long value:snapshot.getSequenceNumbers()){if(value==null)issues.add("Sequence at index "+i+" is null.");i++;}return new PacketOrderValidation(issues);}
}
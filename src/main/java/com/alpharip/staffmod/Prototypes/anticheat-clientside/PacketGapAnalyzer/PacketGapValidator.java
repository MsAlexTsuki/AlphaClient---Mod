package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Checks externally supplied snapshots and analysis limits. */
public final class PacketGapValidator {
 public PacketGapValidation validate(PacketGapSnapshot snapshot,PacketGapSettings settings){List<String> issues=new ArrayList<String>();if(snapshot==null)issues.add("Snapshot is missing.");if(settings==null)issues.add("Settings are missing.");if(snapshot==null||settings==null)return new PacketGapValidation(issues);if(settings.getMaximumObservations()<=0)issues.add("Maximum observations must be positive.");if(settings.getMaximumObservations()>0&&snapshot.size()>settings.getMaximumObservations())issues.add("Snapshot exceeds the configured analysis limit.");int i=0;for(String s:snapshot.getObservations()){if(s==null||s.trim().isEmpty())issues.add("Observation "+i+" is null or blank.");i++;}return new PacketGapValidation(issues);}
}
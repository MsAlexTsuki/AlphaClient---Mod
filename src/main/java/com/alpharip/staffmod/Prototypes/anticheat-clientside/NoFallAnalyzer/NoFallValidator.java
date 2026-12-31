package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Validates records without altering or silently discarding source observations. */
public final class NoFallValidator {
 public NoFallValidation validate(NoFallSnapshot snapshot,NoFallSettings settings){
  List<String> issues=new ArrayList<String>();if(snapshot==null)issues.add("Snapshot is missing.");if(settings==null)issues.add("Settings are missing.");
  if(snapshot==null||settings==null)return new NoFallValidation(issues);
  if(settings.getMaximumObservations()<=0)issues.add("Maximum observation count must be positive.");
  if(settings.getMaximumObservations()>0&&snapshot.size()>settings.getMaximumObservations())issues.add("Snapshot exceeds the configured analysis limit.");
  for(int i=0;i<snapshot.size();i++){NoFallAnalyzer.FallObservation o=snapshot.getObservations().get(i);if(o==null)issues.add("Observation "+i+" is null.");else if(Double.isNaN(o.getFallDistance())||Double.isInfinite(o.getFallDistance()))issues.add("Observation "+i+" has a non-finite fall distance.");}
  return new NoFallValidation(issues);
 }
}
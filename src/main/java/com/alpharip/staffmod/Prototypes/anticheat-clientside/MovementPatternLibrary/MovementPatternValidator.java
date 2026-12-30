package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
import java.util.ArrayList;import java.util.List;
/** Checks analysis inputs without mutating observations. */
public final class MovementPatternValidator {
 public MovementPatternValidation validate(MovementPatternSnapshot snapshot,MovementPatternSettings settings){
  List<String> issues=new ArrayList<String>();if(snapshot==null)issues.add("Snapshot is missing.");if(settings==null)issues.add("Settings are missing.");
  if(snapshot==null||settings==null)return new MovementPatternValidation(issues);
  if(settings.getMaximumObservations()<=0)issues.add("Maximum observation count must be positive.");
  if(settings.getMaximumObservations()>0&&snapshot.size()>settings.getMaximumObservations())issues.add("Snapshot exceeds the configured analysis limit.");
  for(int i=0;i<snapshot.size();i++){Double v=snapshot.getValues().get(i);if(v==null||Double.isNaN(v)||Double.isInfinite(v))issues.add("Observation "+i+" is null or non-finite.");}
  return new MovementPatternValidation(issues);
 }
}
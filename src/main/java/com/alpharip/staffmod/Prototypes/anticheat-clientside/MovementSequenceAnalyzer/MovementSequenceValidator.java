package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Validates analysis inputs without modifying the source snapshot. */
public final class MovementSequenceValidator {
 public MovementSequenceValidation validate(MovementSequenceSnapshot snapshot,MovementSequenceSettings settings){
  List<String> issues=new ArrayList<String>();if(snapshot==null)issues.add("Snapshot is missing.");if(settings==null)issues.add("Settings are missing.");
  if(snapshot==null||settings==null)return new MovementSequenceValidation(issues);
  if(settings.getMaximumSamples()<=0)issues.add("Maximum sample count must be positive.");
  if(settings.getMaximumSamples()>0&&snapshot.size()>settings.getMaximumSamples())issues.add("Snapshot exceeds the configured analysis limit.");
  for(int i=0;i<snapshot.size();i++){Double value=snapshot.getValues().get(i);if(value==null||Double.isNaN(value)||Double.isInfinite(value))issues.add("Sample "+i+" is null or non-finite.");}
  return new MovementSequenceValidation(issues);
 }
}
package com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer;
import java.util.ArrayList;import java.util.List;
/** Validates analysis inputs without interpreting the physical meaning of values. */
public final class IceMovementValidator {
 public IceMovementValidation validate(IceMovementSnapshot snapshot,IceMovementAnalysisSettings settings){
  List<String> issues=new ArrayList<String>();
  if(snapshot==null){issues.add("Ice-movement snapshot is missing.");return new IceMovementValidation(issues);}
  if(settings==null){issues.add("Analysis settings are missing.");return new IceMovementValidation(issues);}
  if(settings.getMaximumObservations()<=0)issues.add("Maximum observation count must be positive.");
  if(settings.getMaximumObservations()>0&&snapshot.size()>settings.getMaximumObservations())issues.add("Snapshot exceeds the configured analysis observation limit.");
  for(int i=0;i<snapshot.getValues().size();i++){Double value=snapshot.getValues().get(i);if(value==null)issues.add("Observation at index "+i+" is null.");else if(Double.isNaN(value)||Double.isInfinite(value))issues.add("Observation at index "+i+" is not finite.");}
  return new IceMovementValidation(issues);
 }
}
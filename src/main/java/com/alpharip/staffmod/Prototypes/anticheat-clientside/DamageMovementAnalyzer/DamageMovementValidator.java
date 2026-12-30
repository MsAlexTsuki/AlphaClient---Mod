package com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer;
import java.util.ArrayList;
import java.util.List;
/** Validates supplied numeric samples and analysis settings. */
public final class DamageMovementValidator {
 public DamageMovementValidation validate(List<Double> samples,DamageMovementSettings settings){
  List<String> issues=new ArrayList<String>();
  if(samples==null)issues.add("Sample list is missing.");
  if(settings==null)issues.add("Analysis settings are missing.");
  if(settings!=null){if(settings.getMaximumSamples()<1)issues.add("Maximum sample count must be positive.");if(Double.isNaN(settings.getSignificantDelta())||Double.isInfinite(settings.getSignificantDelta())||settings.getSignificantDelta()<0)issues.add("Significant delta must be finite and non-negative.");}
  if(samples!=null){if(settings!=null&&settings.getMaximumSamples()>0&&samples.size()>settings.getMaximumSamples())issues.add("Sample count exceeds configured maximum.");for(int i=0;i<samples.size();i++){Double v=samples.get(i);if(v==null||Double.isNaN(v)||Double.isInfinite(v)){issues.add("Sample at index "+i+" is null or non-finite.");}}}
  return new DamageMovementValidation(issues);
 }
}

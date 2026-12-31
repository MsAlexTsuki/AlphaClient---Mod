package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
import java.util.ArrayList;
import java.util.List;
/** Validates supplied observations and sequence-analysis configuration. */
public final class DecelerationValidator {
 public DecelerationValidation validate(List<Double> values,DecelerationSettings settings){
  List<String> issues=new ArrayList<String>();
  if(values==null)issues.add("Observation list is missing.");
  if(settings==null)issues.add("Deceleration settings are missing.");
  if(settings!=null){if(settings.getMaximumObservations()<1)issues.add("Maximum observation count must be positive.");if(Double.isNaN(settings.getMinimumDecrease())||Double.isInfinite(settings.getMinimumDecrease())||settings.getMinimumDecrease()<0.0D)issues.add("Minimum decrease must be finite and non-negative.");}
  if(values!=null){if(settings!=null&&settings.getMaximumObservations()>0&&values.size()>settings.getMaximumObservations())issues.add("Observation count exceeds the configured maximum.");for(int i=0;i<values.size();i++){Double v=values.get(i);if(v==null||Double.isNaN(v)||Double.isInfinite(v))issues.add("Observation at index "+i+" is null or non-finite.");}}
  return new DecelerationValidation(issues);
 }
}

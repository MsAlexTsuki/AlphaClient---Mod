package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.List;
public final class LiquidMovementValidator {
 public LiquidMovementValidation validate(LiquidMovementSnapshot snapshot,LiquidMovementSettings settings){
  List<String> issues=new ArrayList<String>();if(snapshot==null)issues.add("Snapshot is missing.");if(settings==null)issues.add("Settings are missing.");
  if(settings!=null&&settings.getMaximumSamples()<=0)issues.add("Maximum sample count must be positive.");
  if(snapshot!=null&&settings!=null&&settings.getMaximumSamples()>0&&snapshot.size()>settings.getMaximumSamples())issues.add("Snapshot exceeds the configured analysis limit.");
  if(snapshot!=null){int i=0;for(Double value:snapshot.getValues()){if(value==null||Double.isNaN(value)||Double.isInfinite(value))issues.add("Sample "+i+" is null or non-finite.");i++;}}
  return new LiquidMovementValidation(issues);
 }
}
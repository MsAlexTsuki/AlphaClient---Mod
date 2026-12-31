package com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles;
import java.util.ArrayList; import java.util.List; import java.util.Map;
/** Validates snapshot keys and values without imposing detector-specific threshold ranges. */
public final class DetectionThresholdProfileValidator {
 public DetectionThresholdProfileValidation validate(DetectionThresholdProfileSnapshot snapshot){
  List<String> issues=new ArrayList<String>();
  if(snapshot==null){issues.add("Threshold profile snapshot is missing.");return new DetectionThresholdProfileValidation(issues);}
  for(Map.Entry<String,Double> e:snapshot.getThresholds().entrySet()){
   if(e.getKey()==null||e.getKey().trim().isEmpty())issues.add("A profile name is blank.");
   if(e.getValue()==null)issues.add("Profile '"+e.getKey()+"' has a null threshold.");
   else if(Double.isNaN(e.getValue())||Double.isInfinite(e.getValue()))issues.add("Profile '"+e.getKey()+"' has a non-finite threshold.");
  }
  return new DetectionThresholdProfileValidation(issues);
 }
}

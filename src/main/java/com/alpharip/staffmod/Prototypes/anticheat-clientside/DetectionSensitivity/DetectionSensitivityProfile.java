package com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity;
/** Immutable named sensitivity configuration with an explicitly supplied threshold range. */
public final class DetectionSensitivityProfile {
 private final String name; private final DetectionSensitivitySnapshot sensitivity; private final DetectionSensitivityRange thresholdRange;
 public DetectionSensitivityProfile(String name,DetectionSensitivitySnapshot sensitivity,DetectionSensitivityRange thresholdRange){
  if(name==null||name.trim().isEmpty())throw new IllegalArgumentException("profile name is required");
  if(sensitivity==null||thresholdRange==null)throw new IllegalArgumentException("sensitivity and threshold range are required");
  this.name=name;this.sensitivity=sensitivity;this.thresholdRange=thresholdRange;
 }
 public String getName(){return name;} public DetectionSensitivitySnapshot getSensitivity(){return sensitivity;} public DetectionSensitivityRange getThresholdRange(){return thresholdRange;}
 public double resolveThreshold(){return new DetectionSensitivityThresholdMapper().map(sensitivity,thresholdRange);}
}

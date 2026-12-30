package com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles;
/** Immutable single named threshold. Names are trimmed; values must be finite. */
public final class DetectionThresholdProfile {
 private final String name; private final double threshold;
 public DetectionThresholdProfile(String name,double threshold){
  if(name==null||name.trim().isEmpty())throw new IllegalArgumentException("profile name must not be blank");
  if(Double.isNaN(threshold)||Double.isInfinite(threshold))throw new IllegalArgumentException("threshold must be finite");
  this.name=name.trim();this.threshold=threshold;
 }
 public String getName(){return name;} public double getThreshold(){return threshold;}
}

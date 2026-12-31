package com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles;
import java.util.Collections; import java.util.HashMap; import java.util.Map;
/** Immutable defensive snapshot of named threshold values. */
public final class DetectionThresholdProfileSnapshot {
 private final Map<String,Double> thresholds;
 public DetectionThresholdProfileSnapshot(Map<String,Double> source){
  Map<String,Double> copy=new HashMap<String,Double>();
  if(source!=null)copy.putAll(source);
  thresholds=Collections.unmodifiableMap(copy);
 }
 public Map<String,Double> getThresholds(){return thresholds;}
 public int size(){return thresholds.size();}
 public boolean isEmpty(){return thresholds.isEmpty();}
}

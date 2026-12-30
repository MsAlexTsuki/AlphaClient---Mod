package com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles;
import java.util.Collections; import java.util.HashMap; import java.util.Map;
/** Stores named finite detection thresholds; it does not define detector semantics. */
public class DetectionThresholdProfiles {
 private final Map<String,Double> thresholds=new HashMap<String,Double>();
 public synchronized boolean set(String name,double threshold){
  if(name==null||name.trim().isEmpty()||!finite(threshold))return false;
  thresholds.put(name.trim(),threshold);return true;
 }
 public synchronized Double get(String name){return name==null?null:thresholds.get(name.trim());}
 public synchronized Map<String,Double> snapshot(){return Collections.unmodifiableMap(new HashMap<String,Double>(thresholds));}
 public synchronized void clear(){thresholds.clear();}
 private boolean finite(double value){return !Double.isNaN(value)&&!Double.isInfinite(value);}
 public synchronized DetectionThresholdProfileSnapshot detailedSnapshot(){return new DetectionThresholdProfileSnapshot(snapshot());}
 public DetectionThresholdProfileResult review(){return new DetectionThresholdProfileService().review(this);}
}

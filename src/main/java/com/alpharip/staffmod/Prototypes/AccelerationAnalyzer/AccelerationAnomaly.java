package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
public final class AccelerationAnomaly {
 private final String id,previousSampleId,currentSampleId;private final AccelerationAnomalyType type;private final double delta,threshold;private final long detectedAt;
 public AccelerationAnomaly(String id,String previous,String current,AccelerationAnomalyType type,double delta,double threshold,long at){
  if(blank(id)||blank(current)||type==null||Double.isNaN(delta)||Double.isInfinite(delta)||Double.isNaN(threshold)||at<=0)throw new IllegalArgumentException("Invalid anomaly");
  this.id=id;previousSampleId=previous==null?"":previous;currentSampleId=current;this.type=type;this.delta=delta;this.threshold=threshold;detectedAt=at;
 }
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
 public String getId(){return id;}public String getPreviousSampleId(){return previousSampleId;}public String getCurrentSampleId(){return currentSampleId;}
 public AccelerationAnomalyType getType(){return type;}public double getDelta(){return delta;}public double getThreshold(){return threshold;}public long getDetectedAt(){return detectedAt;}
}

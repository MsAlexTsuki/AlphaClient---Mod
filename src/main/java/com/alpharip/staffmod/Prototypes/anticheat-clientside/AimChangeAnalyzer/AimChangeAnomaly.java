package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** Threshold-crossing record; not an automated cheating determination. */
public final class AimChangeAnomaly {
 private final String sourceId; private final long timestampMillis; private final double value,threshold;
 public AimChangeAnomaly(String sourceId,long timestampMillis,double value,double threshold){this.sourceId=sourceId;this.timestampMillis=timestampMillis;this.value=value;this.threshold=threshold;}
 public String getSourceId(){return sourceId;} public long getTimestampMillis(){return timestampMillis;} public double getValue(){return value;} public double getThreshold(){return threshold;}
}
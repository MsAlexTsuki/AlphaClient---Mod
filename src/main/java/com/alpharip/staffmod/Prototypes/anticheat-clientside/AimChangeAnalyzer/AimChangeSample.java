package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** Immutable caller-supplied scalar aim-change observation. */
public final class AimChangeSample {
 private final String sourceId; private final long timestampMillis; private final double value;
 public AimChangeSample(String sourceId,long timestampMillis,double value){this.sourceId=sourceId;this.timestampMillis=timestampMillis;this.value=value;}
 public String getSourceId(){return sourceId;} public long getTimestampMillis(){return timestampMillis;} public double getValue(){return value;}
}
package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
/** Immutable acceleration observation with caller-supplied timestamp and sequence. */
public final class AccelerationSample {
 private final String id,sourceId;private final double value;private final long timestamp,sequence;
 public AccelerationSample(String id,String sourceId,double value,long timestamp,long sequence){
  if(blank(id)||!finite(value)||timestamp<=0||sequence<0)throw new IllegalArgumentException("Invalid acceleration sample");
  this.id=id.trim();this.sourceId=sourceId==null?"":sourceId.trim();this.value=value;this.timestamp=timestamp;this.sequence=sequence;
 }
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
 private static boolean finite(double d){return !Double.isNaN(d)&&!Double.isInfinite(d);}
 public String getId(){return id;}public String getSourceId(){return sourceId;}public double getValue(){return value;}
 public long getTimestamp(){return timestamp;}public long getSequence(){return sequence;}
}

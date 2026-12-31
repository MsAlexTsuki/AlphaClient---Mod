package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** Optional source and inclusive timestamp filter. */
public final class AimVelocityQuery {
 private final String sourceId; private final long startMillis,endMillis;
 public AimVelocityQuery(String sourceId,long startMillis,long endMillis){if(startMillis<0||endMillis<startMillis)throw new IllegalArgumentException("Invalid time range");this.sourceId=sourceId;this.startMillis=startMillis;this.endMillis=endMillis;}
 public static AimVelocityQuery all(){return new AimVelocityQuery(null,0,Long.MAX_VALUE);}
 public String getSourceId(){return sourceId;} public long getStartMillis(){return startMillis;} public long getEndMillis(){return endMillis;}
}
package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** Optional source and inclusive timestamp filter. */
public final class AimChangeQuery {
 private final String sourceId; private final long startMillis,endMillis;
 public AimChangeQuery(String sourceId,long startMillis,long endMillis){if(startMillis<0L||endMillis<startMillis)throw new IllegalArgumentException("Invalid time range");this.sourceId=sourceId;this.startMillis=startMillis;this.endMillis=endMillis;}
 public static AimChangeQuery all(){return new AimChangeQuery(null,0L,Long.MAX_VALUE);}
 public String getSourceId(){return sourceId;} public long getStartMillis(){return startMillis;} public long getEndMillis(){return endMillis;}
}
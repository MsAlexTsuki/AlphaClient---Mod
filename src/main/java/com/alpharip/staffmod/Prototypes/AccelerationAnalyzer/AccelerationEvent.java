package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
public final class AccelerationEvent {
 private final String id,sourceId;private final long timestamp;private final double value;
 public AccelerationEvent(String id,String source,long timestamp,double value){if(id==null||id.trim().isEmpty()||timestamp<=0||Double.isNaN(value)||Double.isInfinite(value))throw new IllegalArgumentException("Invalid acceleration event");this.id=id;sourceId=source==null?"":source;this.timestamp=timestamp;this.value=value;}
 public String getId(){return id;}public String getSourceId(){return sourceId;}public long getTimestamp(){return timestamp;}public double getValue(){return value;}
}

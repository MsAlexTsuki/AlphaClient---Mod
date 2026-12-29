package com.alpharip.staffmod.aimsequenceanalyzer;
/** Local diagnostic record; not dispatched externally. */
public final class AimSequenceEvent {
 private final AimSequenceEventType type;private final long timestampMillis;private final int sampleCount;
 public AimSequenceEvent(AimSequenceEventType type,long timestampMillis,int sampleCount){this.type=type;this.timestampMillis=timestampMillis;this.sampleCount=sampleCount;}
 public AimSequenceEventType getType(){return type;}public long getTimestampMillis(){return timestampMillis;}public int getSampleCount(){return sampleCount;}
}
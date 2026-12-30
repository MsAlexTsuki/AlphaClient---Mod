package com.alpharip.staffmod.aimsequenceanalyzer;
/** Immutable scalar observation with arrival index and capture timestamp. */
public final class AimSequencePoint {
 private final long index,timestampMillis; private final double value;
 public AimSequencePoint(long index,long timestampMillis,double value){this.index=index;this.timestampMillis=timestampMillis;this.value=value;}
 public long getIndex(){return index;} public long getTimestampMillis(){return timestampMillis;} public double getValue(){return value;}
}
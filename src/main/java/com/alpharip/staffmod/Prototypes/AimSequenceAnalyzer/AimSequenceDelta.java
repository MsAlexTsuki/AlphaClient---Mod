package com.alpharip.staffmod.aimsequenceanalyzer;
/** Difference between adjacent observations. */
public final class AimSequenceDelta {
 private final long fromIndex,toIndex;private final double difference;
 public AimSequenceDelta(long fromIndex,long toIndex,double difference){this.fromIndex=fromIndex;this.toIndex=toIndex;this.difference=difference;}
 public long getFromIndex(){return fromIndex;}public long getToIndex(){return toIndex;}public double getDifference(){return difference;}public double getAbsoluteDifference(){return Math.abs(difference);}
}
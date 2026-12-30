package com.alpharip.staffmod.Prototypes.anticheat_clientside.StrafePatternAnalyzer;
/** Raw difference between two adjacent scalar observations; no physical unit is assumed. */
public final class StrafePatternDelta {
 private final int fromIndex,toIndex;private final double difference;
 public StrafePatternDelta(int fromIndex,int toIndex,double difference){this.fromIndex=fromIndex;this.toIndex=toIndex;this.difference=difference;}
 public int getFromIndex(){return fromIndex;}public int getToIndex(){return toIndex;}public double getDifference(){return difference;}
}
package com.alpharip.staffmod.Prototypes.anticheat_clientside.SlimeMovementAnalyzer;
/** Immutable observation with its original zero-based insertion index. */
public final class SlimeMovementSample {
 private final int index;private final double value;
 public SlimeMovementSample(int index,double value){this.index=index;this.value=value;}
 public int getIndex(){return index;}public double getValue(){return value;}
}
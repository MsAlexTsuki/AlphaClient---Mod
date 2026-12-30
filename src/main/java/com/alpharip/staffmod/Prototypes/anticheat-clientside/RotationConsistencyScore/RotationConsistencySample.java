package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
/** One finite value with its insertion-order index. */
public final class RotationConsistencySample {
 private final int index;private final double value;
 public RotationConsistencySample(int index,double value){this.index=index;this.value=value;}
 public int getIndex(){return index;}public double getValue(){return value;}
}
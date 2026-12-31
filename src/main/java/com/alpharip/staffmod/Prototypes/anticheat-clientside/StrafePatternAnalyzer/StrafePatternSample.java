package com.alpharip.staffmod.Prototypes.anticheat_clientside.StrafePatternAnalyzer;
/** Indexed scalar observation copied into an analysis result. */
public final class StrafePatternSample {
 private final int index;private final double value;
 public StrafePatternSample(int index,double value){this.index=index;this.value=value;}
 public int getIndex(){return index;}public double getValue(){return value;}
}
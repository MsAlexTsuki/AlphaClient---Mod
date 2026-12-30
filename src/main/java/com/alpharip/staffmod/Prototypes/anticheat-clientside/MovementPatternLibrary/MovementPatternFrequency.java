package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
/** Exact-value frequency; equality follows Double.compare semantics. */
public final class MovementPatternFrequency {
 private final double value;private final int count;
 public MovementPatternFrequency(double value,int count){this.value=value;this.count=count;}
 public double getValue(){return value;}public int getCount(){return count;}
 public double getProportion(int total){return total<=0?0.0D:(double)count/(double)total;}
}
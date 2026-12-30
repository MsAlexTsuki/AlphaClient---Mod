package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
public final class RotationConsistencyWindow {
 private final int startInclusive,endExclusive;
 public RotationConsistencyWindow(int startInclusive,int endExclusive){if(startInclusive<0||endExclusive<startInclusive)throw new IllegalArgumentException("Invalid half-open index window.");this.startInclusive=startInclusive;this.endExclusive=endExclusive;}
 public int getStartInclusive(){return startInclusive;}public int getEndExclusive(){return endExclusive;}
}
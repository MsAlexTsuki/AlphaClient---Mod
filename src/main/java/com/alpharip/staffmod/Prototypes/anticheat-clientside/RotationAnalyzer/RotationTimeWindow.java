package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
public final class RotationTimeWindow {
 private final long startInclusive,endInclusive;
 public RotationTimeWindow(long startInclusive,long endInclusive){if(startInclusive>endInclusive)throw new IllegalArgumentException("Start must not exceed end.");this.startInclusive=startInclusive;this.endInclusive=endInclusive;}
 public long getStartInclusive(){return startInclusive;}public long getEndInclusive(){return endInclusive;}public boolean contains(long timestamp){return timestamp>=startInclusive&&timestamp<=endInclusive;}
}
package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
/** Inclusive index window over a sequence. */
public final class MovementSequenceWindow {
 private final int startInclusive,endExclusive;
 public MovementSequenceWindow(int startInclusive,int endExclusive){if(startInclusive<0||endExclusive<startInclusive)throw new IllegalArgumentException("Invalid window bounds.");this.startInclusive=startInclusive;this.endExclusive=endExclusive;}
 public int getStartInclusive(){return startInclusive;}public int getEndExclusive(){return endExclusive;}
}
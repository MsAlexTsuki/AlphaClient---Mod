package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
/** Validated half-open observation index range [startInclusive, endExclusive). */
public final class PacketGapWindow {
 private final int start,end;public PacketGapWindow(int start,int end){if(start<0||end<start)throw new IllegalArgumentException("Invalid observation range.");this.start=start;this.end=end;}
 public int getStartInclusive(){return start;}public int getEndExclusive(){return end;}public int length(){return end-start;}
}
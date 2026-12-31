package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
/** Validated half-open index range [startInclusive, endExclusive). */
public final class PacketOrderWindow {
 private final int start,end;public PacketOrderWindow(int start,int end){if(start<0||end<start)throw new IllegalArgumentException("Invalid sequence range.");this.start=start;this.end=end;}
 public int getStartInclusive(){return start;}public int getEndExclusive(){return end;}public int length(){return end-start;}
}
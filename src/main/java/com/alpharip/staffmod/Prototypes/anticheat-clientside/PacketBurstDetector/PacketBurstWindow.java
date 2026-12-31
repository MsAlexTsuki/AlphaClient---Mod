package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
/** Half-open index range over the recorded packet-count windows. */
public final class PacketBurstWindow {
 private final int startInclusive,endExclusive;public PacketBurstWindow(int startInclusive,int endExclusive){if(startInclusive<0||endExclusive<startInclusive)throw new IllegalArgumentException("Invalid window bounds.");this.startInclusive=startInclusive;this.endExclusive=endExclusive;}
 public int getStartInclusive(){return startInclusive;}public int getEndExclusive(){return endExclusive;}
}
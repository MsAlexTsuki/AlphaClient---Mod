package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
/** Immutable evaluation of one supplied window count against one supplied threshold. */
public final class PacketBurstWindowResult {
 private final int index,count,threshold;private final boolean exceeds;
 public PacketBurstWindowResult(int index,int count,int threshold){this.index=index;this.count=count;this.threshold=threshold;this.exceeds=count>threshold;}
 public int getIndex(){return index;}public int getPacketCount(){return count;}public int getThreshold(){return threshold;}public boolean exceedsThreshold(){return exceeds;}
}
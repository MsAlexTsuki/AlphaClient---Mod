package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
/** Analysis-only controls; never changes the original collector. */
public final class PacketOrderSettings {
 private final int maximumSequences;private final boolean includeAdjacentDeltas;
 public PacketOrderSettings(){this(10000,true);}public PacketOrderSettings(int maximumSequences,boolean includeAdjacentDeltas){this.maximumSequences=maximumSequences;this.includeAdjacentDeltas=includeAdjacentDeltas;}
 public int getMaximumSequences(){return maximumSequences;}public boolean isIncludeAdjacentDeltas(){return includeAdjacentDeltas;}
}
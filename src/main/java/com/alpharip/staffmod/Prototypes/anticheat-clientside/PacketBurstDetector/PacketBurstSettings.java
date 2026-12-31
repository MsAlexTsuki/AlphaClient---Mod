package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
/** Analysis-only controls; recording remains unbounded as in the original class. */
public final class PacketBurstSettings {
 private final int maximumWindows,threshold;private final boolean includeDistribution;
 public PacketBurstSettings(int threshold){this(threshold,10000,true);}
 public PacketBurstSettings(int threshold,int maximumWindows,boolean includeDistribution){this.threshold=threshold;this.maximumWindows=maximumWindows;this.includeDistribution=includeDistribution;}
 public int getThreshold(){return threshold;}public int getMaximumWindows(){return maximumWindows;}public boolean isIncludeDistribution(){return includeDistribution;}
}
package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
/** Analysis-only bounds; never changes the original store's capacity or behavior. */
public final class PacketCounterSettings {
 private final int maximumEntries;private final boolean includeValueLengths;
 public PacketCounterSettings(){this(10000,true);}public PacketCounterSettings(int maximumEntries,boolean includeValueLengths){this.maximumEntries=maximumEntries;this.includeValueLengths=includeValueLengths;}
 public int getMaximumEntries(){return maximumEntries;}public boolean isIncludeValueLengths(){return includeValueLengths;}
}
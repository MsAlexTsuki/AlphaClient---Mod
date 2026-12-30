package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
/** Analysis-only controls; they do not alter the original collector. */
public final class PacketGapSettings {
 private final int maximumObservations;private final boolean detectDuplicates;
 public PacketGapSettings(){this(10000,true);}public PacketGapSettings(int maximumObservations,boolean detectDuplicates){this.maximumObservations=maximumObservations;this.detectDuplicates=detectDuplicates;}
 public int getMaximumObservations(){return maximumObservations;}public boolean isDetectDuplicates(){return detectDuplicates;}
}
package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
/** Analysis-only controls; they do not constrain the original collector. */
public final class PacketSequenceSettings {
 private final int maximumObservations;private final boolean includeFrequencyTable;
 public PacketSequenceSettings(){this(10000,true);}public PacketSequenceSettings(int maximumObservations,boolean includeFrequencyTable){this.maximumObservations=maximumObservations;this.includeFrequencyTable=includeFrequencyTable;}
 public int getMaximumObservations(){return maximumObservations;}public boolean isIncludeFrequencyTable(){return includeFrequencyTable;}
}
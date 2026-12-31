package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
/** Analysis-only resource and calculation settings; the source collector remains unbounded. */
public final class MovementPatternSettings {
 private final int maximumObservations;private final boolean includeFrequencies;
 public MovementPatternSettings(){this(10000,true);}
 public MovementPatternSettings(int maximumObservations,boolean includeFrequencies){this.maximumObservations=maximumObservations;this.includeFrequencies=includeFrequencies;}
 public int getMaximumObservations(){return maximumObservations;}public boolean isIncludeFrequencies(){return includeFrequencies;}
}
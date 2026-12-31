package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
/** Analysis limits only; original synchronized collection remains unbounded. */
public final class NoFallSettings {
 private final int maximumObservations;private final boolean includeDistanceStatistics;
 public NoFallSettings(){this(10000,true);}public NoFallSettings(int maximumObservations,boolean includeDistanceStatistics){this.maximumObservations=maximumObservations;this.includeDistanceStatistics=includeDistanceStatistics;}
 public int getMaximumObservations(){return maximumObservations;}public boolean isIncludeDistanceStatistics(){return includeDistanceStatistics;}
}
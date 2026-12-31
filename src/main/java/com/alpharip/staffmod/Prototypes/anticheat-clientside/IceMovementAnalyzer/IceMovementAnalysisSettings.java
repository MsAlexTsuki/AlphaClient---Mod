package com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer;
/** Analysis limits only; recording in IceMovementAnalyzer remains uncapped. */
public final class IceMovementAnalysisSettings {
 public static final int DEFAULT_MAX_OBSERVATIONS=10000;
 private final int maximumObservations;
 public IceMovementAnalysisSettings(int maximumObservations){this.maximumObservations=maximumObservations;}
 public int getMaximumObservations(){return maximumObservations;}
 public static IceMovementAnalysisSettings defaults(){return new IceMovementAnalysisSettings(DEFAULT_MAX_OBSERVATIONS);}
}
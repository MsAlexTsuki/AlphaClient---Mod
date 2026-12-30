package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
/** Bounds and thresholds for sample-index based sequence analysis. */
public final class DecelerationSettings {
 private final int maximumObservations; private final double minimumDecrease;
 public DecelerationSettings(){this(10000,0.0D);}
 public DecelerationSettings(int maximumObservations,double minimumDecrease){this.maximumObservations=maximumObservations;this.minimumDecrease=minimumDecrease;}
 public int getMaximumObservations(){return maximumObservations;} public double getMinimumDecrease(){return minimumDecrease;}
}

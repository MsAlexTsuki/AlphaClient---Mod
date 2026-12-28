package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** Observation whose positive speed-loss rate exceeds a configured threshold. */
public final class AimDecelerationAnomaly {
 private final AimDecelerationObservation observation; private final double threshold;
 public AimDecelerationAnomaly(AimDecelerationObservation observation,double threshold){if(observation==null||Double.isNaN(threshold)||Double.isInfinite(threshold)||threshold<0)throw new IllegalArgumentException("Invalid anomaly");this.observation=observation;this.threshold=threshold;}
 public AimDecelerationObservation getObservation(){return observation;} public double getThreshold(){return threshold;}
}
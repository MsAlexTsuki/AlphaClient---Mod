package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
/** Analysis-only bounds. Does not constrain the legacy collector. */
public final class RotationAnalysisSettings {
 private final int maximumSamples; private final double maximumDeltaMagnitude;
 public RotationAnalysisSettings(int maximumSamples,double maximumDeltaMagnitude){this.maximumSamples=maximumSamples;this.maximumDeltaMagnitude=maximumDeltaMagnitude;}
 public int getMaximumSamples(){return maximumSamples;} public double getMaximumDeltaMagnitude(){return maximumDeltaMagnitude;}
}
package com.alpharip.staffmod.Prototypes.anticheat_clientside.SpeedAnalyzer;
/** Bounds the number of samples analyzed; no speed or cheat threshold is assumed. */
public final class SpeedAnalysisSettings {
 private final int maximumSamples;
 public SpeedAnalysisSettings(int maximumSamples){this.maximumSamples=maximumSamples;}
 public int getMaximumSamples(){return maximumSamples;}
}
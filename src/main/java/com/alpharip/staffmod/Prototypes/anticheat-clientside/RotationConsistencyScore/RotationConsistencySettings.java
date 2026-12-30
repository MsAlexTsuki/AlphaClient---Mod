package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
/** Analysis limits only; no score scale, target band or cheat threshold is assumed. */
public final class RotationConsistencySettings {
 private final int maximumSamples;
 public RotationConsistencySettings(int maximumSamples){this.maximumSamples=maximumSamples;}
 public int getMaximumSamples(){return maximumSamples;}
}
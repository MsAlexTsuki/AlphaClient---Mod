package com.alpharip.staffmod.Prototypes.anticheat_clientside.SlimeMovementAnalyzer;
/** Configures bounded descriptive analysis; does not define a slime speed or cheat threshold. */
public final class SlimeMovementSettings {
 private final int maximumSamples;
 public SlimeMovementSettings(int maximumSamples){this.maximumSamples=maximumSamples;}
 public int getMaximumSamples(){return maximumSamples;}
}
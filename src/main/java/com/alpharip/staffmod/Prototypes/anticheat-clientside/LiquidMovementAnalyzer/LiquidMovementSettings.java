package com.alpharip.staffmod.staffops.ideas;
public final class LiquidMovementSettings {
 private final int maximumSamples;
 public LiquidMovementSettings(){this(10000);} public LiquidMovementSettings(int maximumSamples){this.maximumSamples=maximumSamples;}
 public int getMaximumSamples(){return maximumSamples;}
}
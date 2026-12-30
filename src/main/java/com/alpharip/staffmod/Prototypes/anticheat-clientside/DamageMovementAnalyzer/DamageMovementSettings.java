package com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer;
/** Configuration for generic numeric observation analysis. */
public final class DamageMovementSettings {
 private final int maximumSamples; private final double significantDelta;
 public DamageMovementSettings(){this(10000,0.0D);}
 public DamageMovementSettings(int maximumSamples,double significantDelta){this.maximumSamples=maximumSamples;this.significantDelta=significantDelta;}
 public int getMaximumSamples(){return maximumSamples;} public double getSignificantDelta(){return significantDelta;}
}

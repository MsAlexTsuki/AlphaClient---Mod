package com.alpharip.staffmod.Prototypes.anticheat_clientside.StrafePatternAnalyzer;
/** Controls analysis resource bounds only; it defines no strafe threshold or movement semantics. */
public final class StrafePatternSettings {
 private final int maximumObservations;
 public StrafePatternSettings(int maximumObservations){this.maximumObservations=maximumObservations;}
 public int getMaximumObservations(){return maximumObservations;}
}
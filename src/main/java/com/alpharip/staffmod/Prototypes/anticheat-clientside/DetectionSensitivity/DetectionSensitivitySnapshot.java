package com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity;
/** Immutable point-in-time copy of a normalized sensitivity value. */
public final class DetectionSensitivitySnapshot {
 private final double value;
 public DetectionSensitivitySnapshot(double value){
  if(Double.isNaN(value)||Double.isInfinite(value)||value<0.0D||value>1.0D)throw new IllegalArgumentException("value must be finite and between 0 and 1");
  this.value=value;
 }
 public double getValue(){return value;}
}

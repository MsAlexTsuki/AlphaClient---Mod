package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** Applies a configurable radial-independent per-axis deadzone and sensitivity. */
public final class GamepadAxisProcessor {
 public double process(double raw,double deadzone,double sensitivity,boolean invert){
  if(Double.isNaN(raw)||Double.isInfinite(raw)||Double.isNaN(deadzone)||deadzone<0||deadzone>=1||Double.isNaN(sensitivity)||sensitivity<=0)return 0.0D;
  double clamped=Math.max(-1.0D,Math.min(1.0D,raw));
  double magnitude=Math.abs(clamped);if(magnitude<=deadzone)return 0.0D;
  double scaled=(magnitude-deadzone)/(1.0D-deadzone);double value=Math.copySign(Math.min(1.0D,scaled*sensitivity),clamped);
  return invert?-value:value;
 }
}

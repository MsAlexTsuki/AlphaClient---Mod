package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** Immutable retention, window, and deceleration threshold settings. */
public final class AimDecelerationSettings {
 private final boolean enabled; private final int maxSamples,windowSize; private final double minimumDeceleration,steadySpeedDelta;
 public AimDecelerationSettings(){this(true,4096,120,0.0D,0.0D);}
 public AimDecelerationSettings(boolean enabled,int maxSamples,int windowSize,double minimumDeceleration,double steadySpeedDelta){
  if(maxSamples<1||windowSize<1||windowSize>maxSamples||!valid(minimumDeceleration)||!valid(steadySpeedDelta))throw new IllegalArgumentException("Invalid deceleration settings");
  this.enabled=enabled;this.maxSamples=maxSamples;this.windowSize=windowSize;this.minimumDeceleration=minimumDeceleration;this.steadySpeedDelta=steadySpeedDelta;
 }
 private static boolean valid(double v){return !Double.isNaN(v)&&!Double.isInfinite(v)&&v>=0;}
 public boolean isEnabled(){return enabled;} public int getMaxSamples(){return maxSamples;} public int getWindowSize(){return windowSize;}
 public double getMinimumDeceleration(){return minimumDeceleration;} public double getSteadySpeedDelta(){return steadySpeedDelta;}
}
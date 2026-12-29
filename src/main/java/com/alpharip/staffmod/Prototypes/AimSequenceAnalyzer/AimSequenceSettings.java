package com.alpharip.staffmod.aimsequenceanalyzer;
/** Local sample/window limits and trend tolerance. */
public final class AimSequenceSettings {
 private final boolean enabled; private final int maximumSamples,windowSize; private final double trendTolerance;
 public AimSequenceSettings(){this(true,10000,1000,0.000001D);}
 public AimSequenceSettings(boolean enabled,int maximumSamples,int windowSize,double trendTolerance){
  if(maximumSamples<1||windowSize<1||windowSize>maximumSamples||Double.isNaN(trendTolerance)||Double.isInfinite(trendTolerance)||trendTolerance<0)throw new IllegalArgumentException("Invalid settings");
  this.enabled=enabled;this.maximumSamples=maximumSamples;this.windowSize=windowSize;this.trendTolerance=trendTolerance;
 }
 public boolean isEnabled(){return enabled;} public int getMaximumSamples(){return maximumSamples;} public int getWindowSize(){return windowSize;} public double getTrendTolerance(){return trendTolerance;}
}
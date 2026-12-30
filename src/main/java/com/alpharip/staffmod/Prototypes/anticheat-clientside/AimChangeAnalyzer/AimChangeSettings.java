package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** Immutable retention, window, neutral-band, and anomaly threshold settings. */
public final class AimChangeSettings {
 private final boolean enabled; private final int maxSamples,windowSize; private final double neutralThreshold,spikeThreshold;
 public AimChangeSettings(){this(true,4096,120,0.0D,0.0D);}
 public AimChangeSettings(boolean enabled,int maxSamples,int windowSize,double neutralThreshold,double spikeThreshold){
  if(maxSamples<1||windowSize<1||windowSize>maxSamples||!valid(neutralThreshold)||!valid(spikeThreshold))throw new IllegalArgumentException("Invalid aim-change settings");
  this.enabled=enabled;this.maxSamples=maxSamples;this.windowSize=windowSize;this.neutralThreshold=neutralThreshold;this.spikeThreshold=spikeThreshold;
 }
 private static boolean valid(double v){return !Double.isNaN(v)&&!Double.isInfinite(v)&&v>=0.0D;}
 public boolean isEnabled(){return enabled;} public int getMaxSamples(){return maxSamples;} public int getWindowSize(){return windowSize;}
 public double getNeutralThreshold(){return neutralThreshold;} public double getSpikeThreshold(){return spikeThreshold;}
}
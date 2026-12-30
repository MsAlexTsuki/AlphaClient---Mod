package com.alpharip.staffmod.autoclickpatterndetector;
/** Immutable thresholds and retention limits for descriptive analysis. */
public final class ClickPatternSettings{
 private final int minimumSamples,maximumSamples,historyLimit;private final long burstThresholdMillis;private final double consistencyThreshold;
 public ClickPatternSettings(int min,int max,long burst,double consistency,int history){minimumSamples=min;maximumSamples=max;burstThresholdMillis=burst;consistencyThreshold=consistency;historyLimit=history;}
 public static ClickPatternSettings defaults(){return new ClickPatternSettings(5,2000,100L,0.15D,100);}
 public int getMinimumSamples(){return minimumSamples;}public int getMaximumSamples(){return maximumSamples;}public int getHistoryLimit(){return historyLimit;}
 public long getBurstThresholdMillis(){return burstThresholdMillis;}public double getConsistencyThreshold(){return consistencyThreshold;}
}
package com.alpharip.staffmod.clickconsistencianalyzer;

/** Immutable limits for interval analysis and rolling consistency windows. */
public final class ClickConsistencySettings {
 private final int maximumSamples,historyLimit,windowIntervals,minimumWindowIntervals; private final double changeThreshold;
 public ClickConsistencySettings(int maximumSamples,int historyLimit,int windowIntervals,int minimumWindowIntervals,double changeThreshold){
  this.maximumSamples=Math.max(2,maximumSamples);this.historyLimit=Math.max(1,historyLimit);this.windowIntervals=Math.max(2,windowIntervals);
  this.minimumWindowIntervals=Math.max(2,Math.min(this.windowIntervals,minimumWindowIntervals));
  this.changeThreshold=Double.isNaN(changeThreshold)||Double.isInfinite(changeThreshold)?1.0D:Math.max(0.0D,changeThreshold);
 }
 public static ClickConsistencySettings defaults(){return new ClickConsistencySettings(10000,100,10,5,0.65D);}
 public int getMaximumSamples(){return maximumSamples;} public int getHistoryLimit(){return historyLimit;}
 public int getWindowIntervals(){return windowIntervals;} public int getMinimumWindowIntervals(){return minimumWindowIntervals;}
 public double getChangeThreshold(){return changeThreshold;}
}

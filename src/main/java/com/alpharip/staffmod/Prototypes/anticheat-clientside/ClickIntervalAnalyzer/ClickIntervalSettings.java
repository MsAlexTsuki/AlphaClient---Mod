package com.alpharip.staffmod.clickintervalanalyzer;
/** Immutable bounded limits for one analysis pipeline. */
public final class ClickIntervalSettings {
 private final int maximumTimestamps,histogramBuckets,historyLimit,windowSize;
 public ClickIntervalSettings(int maximumTimestamps,int histogramBuckets,int historyLimit,int windowSize){this.maximumTimestamps=Math.max(2,Math.min(100000,maximumTimestamps));this.histogramBuckets=Math.max(1,Math.min(100,histogramBuckets));this.historyLimit=Math.max(1,Math.min(10000,historyLimit));this.windowSize=Math.max(2,Math.min(10000,windowSize));}
 public static ClickIntervalSettings defaults(){return new ClickIntervalSettings(10000,10,100,20);}
 public int getMaximumTimestamps(){return maximumTimestamps;} public int getHistogramBuckets(){return histogramBuckets;} public int getHistoryLimit(){return historyLimit;} public int getWindowSize(){return windowSize;}
}
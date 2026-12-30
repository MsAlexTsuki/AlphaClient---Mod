package com.alpharip.staffmod.clickintervalanalyzer;
public final class ClickIntervalOutlier {
 private final int intervalIndex; private final double durationMillis;
 public ClickIntervalOutlier(int intervalIndex,double durationMillis){this.intervalIndex=intervalIndex;this.durationMillis=durationMillis;}
 public int getIntervalIndex(){return intervalIndex;} public double getDurationMillis(){return durationMillis;}
}
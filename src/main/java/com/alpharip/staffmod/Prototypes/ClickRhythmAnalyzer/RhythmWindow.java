package com.alpharip.staffmod.clickrhythmanalyzer;
/** Consecutive interval-window summary. */
public final class RhythmWindow {
 private final int startIndex,count;private final double meanMillis,standardDeviationMillis;
 public RhythmWindow(int start,int count,double mean,double sd){startIndex=start;this.count=count;meanMillis=mean;standardDeviationMillis=sd;}
 public int getStartIndex(){return startIndex;} public int getCount(){return count;} public double getMeanMillis(){return meanMillis;} public double getStandardDeviationMillis(){return standardDeviationMillis;}
}

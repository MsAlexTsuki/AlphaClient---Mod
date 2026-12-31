package com.alpharip.staffmod.clickconsistencianalyzer;

/** Statistics for one contiguous group of adjacent intervals. */
public final class ClickConsistencyWindow {
 private final int startIntervalIndex,endIntervalIndex,count;private final long startMillis,endMillis;private final double meanMillis,coefficientOfVariation;
 public ClickConsistencyWindow(int start,int end,int count,long startTime,long endTime,double mean,double cv){startIntervalIndex=start;endIntervalIndex=end;this.count=count;startMillis=startTime;endMillis=endTime;meanMillis=mean;coefficientOfVariation=cv;}
 public int getStartIntervalIndex(){return startIntervalIndex;}public int getEndIntervalIndex(){return endIntervalIndex;}public int getIntervalCount(){return count;}
 public long getStartMillis(){return startMillis;}public long getEndMillis(){return endMillis;}public double getMeanMillis(){return meanMillis;}public double getCoefficientOfVariation(){return coefficientOfVariation;}
}

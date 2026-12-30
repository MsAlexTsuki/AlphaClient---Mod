package com.alpharip.staffmod.clickburstanalyzer;

/** Aggregate statistics for adjacent timestamp intervals. */
public final class ClickBurstIntervalStatistics {
 private final int count; private final long min,max; private final double mean,median,deviation;
 public ClickBurstIntervalStatistics(int count,long min,long max,double mean,double median,double deviation){this.count=count;this.min=min;this.max=max;this.mean=mean;this.median=median;this.deviation=deviation;}
 public int getCount(){return count;} public long getMinimumMillis(){return min;} public long getMaximumMillis(){return max;} public double getMeanMillis(){return mean;} public double getMedianMillis(){return median;} public double getStandardDeviationMillis(){return deviation;} public double getAverageCps(){return mean<=0.0D?0.0D:1000.0D/mean;}
}

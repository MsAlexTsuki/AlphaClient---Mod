package com.alpharip.staffmod.autoclickpatterndetector;
/** Immutable descriptive interval statistics. */
public final class ClickPatternStatistics{
 private final int count;private final long min,max;private final double mean,median,deviation,coefficient;
 public ClickPatternStatistics(int n,long min,long max,double mean,double median,double deviation,double coefficient){count=n;this.min=min;this.max=max;this.mean=mean;this.median=median;this.deviation=deviation;this.coefficient=coefficient;}
 public int getCount(){return count;}public long getMinimumMillis(){return min;}public long getMaximumMillis(){return max;}public double getMeanMillis(){return mean;}public double getMedianMillis(){return median;}public double getStandardDeviationMillis(){return deviation;}public double getCoefficientOfVariation(){return coefficient;}
}
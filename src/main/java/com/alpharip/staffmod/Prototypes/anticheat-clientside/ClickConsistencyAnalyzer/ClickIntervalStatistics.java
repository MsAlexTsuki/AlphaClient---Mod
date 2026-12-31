package com.alpharip.staffmod.clickconsistencianalyzer;

/** Distribution statistics for adjacent click intervals. */
public final class ClickIntervalStatistics {
 private final int count;private final long minimum,maximum;private final double mean,median,standardDeviation,coefficientOfVariation,medianAbsoluteDeviation;
 public ClickIntervalStatistics(int count,long min,long max,double mean,double median,double sd,double cv,double mad){this.count=count;minimum=min;maximum=max;this.mean=mean;this.median=median;standardDeviation=sd;coefficientOfVariation=cv;medianAbsoluteDeviation=mad;}
 public int getCount(){return count;}public long getMinimumMillis(){return minimum;}public long getMaximumMillis(){return maximum;}
 public double getMeanMillis(){return mean;}public double getMedianMillis(){return median;}public double getStandardDeviationMillis(){return standardDeviation;}
 public double getCoefficientOfVariation(){return coefficientOfVariation;}public double getMedianAbsoluteDeviationMillis(){return medianAbsoluteDeviation;}
 public double getAverageCps(){return mean<=0.0D?0.0D:1000.0D/mean;}
}

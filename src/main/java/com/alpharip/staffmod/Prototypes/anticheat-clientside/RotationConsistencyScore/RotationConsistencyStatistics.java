package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
public final class RotationConsistencyStatistics {
 private final int count;private final double min,max,mean,median,p25,p75,variance,stddev,range;
 public RotationConsistencyStatistics(int count,double min,double max,double mean,double median,double p25,double p75,double variance,double stddev,double range){this.count=count;this.min=min;this.max=max;this.mean=mean;this.median=median;this.p25=p25;this.p75=p75;this.variance=variance;this.stddev=stddev;this.range=range;}
 public int getCount(){return count;}public double getMinimum(){return min;}public double getMaximum(){return max;}public double getMean(){return mean;}public double getMedian(){return median;}public double getP25(){return p25;}public double getP75(){return p75;}public double getVariance(){return variance;}public double getStandardDeviation(){return stddev;}public double getRange(){return range;}
}
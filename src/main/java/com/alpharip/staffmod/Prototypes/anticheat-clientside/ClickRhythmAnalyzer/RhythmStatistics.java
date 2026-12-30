package com.alpharip.staffmod.clickrhythmanalyzer;
/** Aggregate interval statistics; standard deviation uses the population definition. */
public final class RhythmStatistics {
 private final int count;private final double min,max,mean,median,standardDeviation,coefficientOfVariation,medianAbsoluteDeviation,ratePerSecond;
 public RhythmStatistics(int count,double min,double max,double mean,double median,double sd,double cv,double mad,double rate){this.count=count;this.min=min;this.max=max;this.mean=mean;this.median=median;standardDeviation=sd;coefficientOfVariation=cv;medianAbsoluteDeviation=mad;ratePerSecond=rate;}
 public int getCount(){return count;} public double getMin(){return min;} public double getMax(){return max;} public double getMean(){return mean;} public double getMedian(){return median;}
 public double getStandardDeviation(){return standardDeviation;} public double getCoefficientOfVariation(){return coefficientOfVariation;} public double getMedianAbsoluteDeviation(){return medianAbsoluteDeviation;} public double getRatePerSecond(){return ratePerSecond;}
}

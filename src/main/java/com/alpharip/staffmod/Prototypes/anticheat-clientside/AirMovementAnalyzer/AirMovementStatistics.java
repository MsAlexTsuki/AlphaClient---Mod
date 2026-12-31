package com.alpharip.staffmod.airmovementanalyzer;

/** Descriptive statistics only; no thresholds or anti-cheat verdicts are implied. */
public final class AirMovementStatistics {
    private final int count; private final double average,min,max,variance; private final boolean available;
    public AirMovementStatistics(int count,double average,double min,double max,double variance,boolean available){this.count=count;this.average=average;this.min=min;this.max=max;this.variance=variance;this.available=available;}
    public int getCount(){return count;} public double getAverage(){return average;} public double getMin(){return min;} public double getMax(){return max;} public double getVariance(){return variance;} public double getStandardDeviation(){return Math.sqrt(variance);} public boolean isAvailable(){return available;}
}

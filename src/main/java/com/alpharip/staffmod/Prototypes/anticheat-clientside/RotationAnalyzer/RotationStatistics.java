package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
/** Descriptive statistics over combined yaw/pitch delta magnitudes. */
public final class RotationStatistics {
 private final int count;private final double minimum,maximum,mean,median,p95;
 public RotationStatistics(int count,double minimum,double maximum,double mean,double median,double p95){this.count=count;this.minimum=minimum;this.maximum=maximum;this.mean=mean;this.median=median;this.p95=p95;}
 public int getCount(){return count;}public double getMinimum(){return minimum;}public double getMaximum(){return maximum;}public double getMean(){return mean;}public double getMedian(){return median;}public double getP95(){return p95;}
}
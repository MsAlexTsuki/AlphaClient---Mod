package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
/** Immutable descriptive metrics for a scalar sequence. */
public final class MovementSequenceStatistics {
 private final int count,negative,zero,positive,rising,falling,equal;private final double sum,mean,min,max,median,variance,stddev,meanAbsoluteStep,p90,p95;
 public MovementSequenceStatistics(int count,int negative,int zero,int positive,int rising,int falling,int equal,double sum,double mean,double min,double max,double median,double variance,double stddev,double meanAbsoluteStep,double p90,double p95){
  this.count=count;this.negative=negative;this.zero=zero;this.positive=positive;this.rising=rising;this.falling=falling;this.equal=equal;this.sum=sum;this.mean=mean;this.min=min;this.max=max;this.median=median;this.variance=variance;this.stddev=stddev;this.meanAbsoluteStep=meanAbsoluteStep;this.p90=p90;this.p95=p95;
 }
 public int getCount(){return count;}public int getNegativeCount(){return negative;}public int getZeroCount(){return zero;}public int getPositiveCount(){return positive;}
 public int getRisingTransitions(){return rising;}public int getFallingTransitions(){return falling;}public int getEqualTransitions(){return equal;}
 public double getSum(){return sum;}public double getMean(){return mean;}public double getMinimum(){return min;}public double getMaximum(){return max;}public double getMedian(){return median;}
 public double getPopulationVariance(){return variance;}public double getPopulationStandardDeviation(){return stddev;}public double getMeanAbsoluteStep(){return meanAbsoluteStep;}
 public double getP90(){return p90;}public double getP95(){return p95;}
}
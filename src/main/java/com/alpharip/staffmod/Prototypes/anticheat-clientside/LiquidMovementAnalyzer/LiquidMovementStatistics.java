package com.alpharip.staffmod.staffops.ideas;
public final class LiquidMovementStatistics {
 private final int count,negative,zero,positive,rising,falling,equal; private final double min,max,mean,median,standardDeviation,averageAbsoluteChange;
 public LiquidMovementStatistics(int count,int negative,int zero,int positive,int rising,int falling,int equal,double min,double max,double mean,double median,double sd,double change){
  this.count=count;this.negative=negative;this.zero=zero;this.positive=positive;this.rising=rising;this.falling=falling;this.equal=equal;this.min=min;this.max=max;this.mean=mean;this.median=median;this.standardDeviation=sd;this.averageAbsoluteChange=change;
 }
 public int getCount(){return count;} public int getNegativeCount(){return negative;} public int getZeroCount(){return zero;} public int getPositiveCount(){return positive;}
 public int getRisingCount(){return rising;} public int getFallingCount(){return falling;} public int getEqualCount(){return equal;}
 public double getMinimum(){return min;} public double getMaximum(){return max;} public double getMean(){return mean;} public double getMedian(){return median;}
 public double getStandardDeviation(){return standardDeviation;} public double getAverageAbsoluteChange(){return averageAbsoluteChange;}
}
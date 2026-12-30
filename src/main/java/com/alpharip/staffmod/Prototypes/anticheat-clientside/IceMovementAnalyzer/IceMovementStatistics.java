package com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer;
/** Immutable descriptive statistics; no movement classification is implied. */
public final class IceMovementStatistics {
 private final int count,negativeCount,zeroCount,positiveCount;private final double mean;private final Double minimum,maximum,median;
 public IceMovementStatistics(int count,int negativeCount,int zeroCount,int positiveCount,double mean,Double minimum,Double maximum,Double median){this.count=count;this.negativeCount=negativeCount;this.zeroCount=zeroCount;this.positiveCount=positiveCount;this.mean=mean;this.minimum=minimum;this.maximum=maximum;this.median=median;}
 public int getCount(){return count;}public int getNegativeCount(){return negativeCount;}public int getZeroCount(){return zeroCount;}public int getPositiveCount(){return positiveCount;}public double getMean(){return mean;}public Double getMinimum(){return minimum;}public Double getMaximum(){return maximum;}public Double getMedian(){return median;}
}
package com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer;
/** Immutable descriptive statistics for a numeric sequence. */
public final class DamageMovementStatistics {
 private final int count,positiveChanges,negativeChanges,unchangedChanges,significantChanges;
 private final double min,max,mean,median,standardDeviation,first,last,totalChange,meanAbsoluteChange;
 public DamageMovementStatistics(int count,int positive,int negative,int unchanged,int significant,double min,double max,double mean,double median,double sd,double first,double last,double total,double meanAbs){
  this.count=count;positiveChanges=positive;negativeChanges=negative;unchangedChanges=unchanged;significantChanges=significant;this.min=min;this.max=max;this.mean=mean;this.median=median;standardDeviation=sd;this.first=first;this.last=last;totalChange=total;meanAbsoluteChange=meanAbs;
 }
 public int getCount(){return count;} public int getPositiveChanges(){return positiveChanges;} public int getNegativeChanges(){return negativeChanges;} public int getUnchangedChanges(){return unchangedChanges;} public int getSignificantChanges(){return significantChanges;}
 public double getMin(){return min;} public double getMax(){return max;} public double getMean(){return mean;} public double getMedian(){return median;} public double getStandardDeviation(){return standardDeviation;} public double getFirst(){return first;} public double getLast(){return last;} public double getTotalChange(){return totalChange;} public double getMeanAbsoluteChange(){return meanAbsoluteChange;}
}

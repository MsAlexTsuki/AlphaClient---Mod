package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
/** Immutable aggregate statistics for discrete observation differences. */
public final class DecelerationStatistics {
 private final int count,decreases,increases,unchanged,significantDecreases;
 private final double min,max,mean,first,last,totalChange,meanChange,meanAbsoluteChange,meanSecondDifference,largestDecrease;
 public DecelerationStatistics(int count,int decreases,int increases,int unchanged,int significant,double min,double max,double mean,double first,double last,double total,double meanChange,double meanAbs,double meanSecond,double largestDecrease){
  this.count=count;this.decreases=decreases;this.increases=increases;this.unchanged=unchanged;significantDecreases=significant;this.min=min;this.max=max;this.mean=mean;this.first=first;this.last=last;totalChange=total;this.meanChange=meanChange;meanAbsoluteChange=meanAbs;meanSecondDifference=meanSecond;this.largestDecrease=largestDecrease;
 }
 public int getCount(){return count;} public int getDecreases(){return decreases;} public int getIncreases(){return increases;} public int getUnchanged(){return unchanged;} public int getSignificantDecreases(){return significantDecreases;}
 public double getMin(){return min;} public double getMax(){return max;} public double getMean(){return mean;} public double getFirst(){return first;} public double getLast(){return last;} public double getTotalChange(){return totalChange;} public double getMeanChange(){return meanChange;} public double getMeanAbsoluteChange(){return meanAbsoluteChange;} public double getMeanSecondDifference(){return meanSecondDifference;} public double getLargestDecrease(){return largestDecrease;}
}

package com.alpharip.staffmod.staffops.ideas;

/** Immutable descriptive statistics for supplied jump records. */
public final class JumpStatistics {
 private final int count,reversedTimestampCount,zeroDurationCount,positiveDurationCount,finiteHeightCount,nonFiniteHeightCount,negativeHeightCount;
 private final long minimumDuration,maximumDuration;private final double averageDuration,minimumHeight,maximumHeight,averageHeight;
 private final boolean hasDurations,hasFiniteHeights;
 public JumpStatistics(int count,int reversed,int zero,int positive,int finite,int nonFinite,int negative,boolean hasDurations,long minDuration,long maxDuration,double avgDuration,boolean hasHeights,double minHeight,double maxHeight,double avgHeight){
  this.count=count;reversedTimestampCount=reversed;zeroDurationCount=zero;positiveDurationCount=positive;finiteHeightCount=finite;nonFiniteHeightCount=nonFinite;negativeHeightCount=negative;
  this.hasDurations=hasDurations;minimumDuration=minDuration;maximumDuration=maxDuration;averageDuration=avgDuration;hasFiniteHeights=hasHeights;minimumHeight=minHeight;maximumHeight=maxHeight;averageHeight=avgHeight;
 }
 public int getCount(){return count;}public int getReversedTimestampCount(){return reversedTimestampCount;}public int getZeroDurationCount(){return zeroDurationCount;}public int getPositiveDurationCount(){return positiveDurationCount;}
 public int getFiniteHeightCount(){return finiteHeightCount;}public int getNonFiniteHeightCount(){return nonFiniteHeightCount;}public int getNegativeHeightCount(){return negativeHeightCount;}
 public boolean hasDurations(){return hasDurations;}public long getMinimumDuration(){return minimumDuration;}public long getMaximumDuration(){return maximumDuration;}public double getAverageDuration(){return averageDuration;}
 public boolean hasFiniteHeights(){return hasFiniteHeights;}public double getMinimumHeight(){return minimumHeight;}public double getMaximumHeight(){return maximumHeight;}public double getAverageHeight(){return averageHeight;}
}

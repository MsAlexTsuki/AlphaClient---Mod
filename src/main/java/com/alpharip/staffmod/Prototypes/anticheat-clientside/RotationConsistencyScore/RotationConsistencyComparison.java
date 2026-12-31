package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
public final class RotationConsistencyComparison {
 private final int firstCount,secondCount;private final double firstMean,secondMean,meanDifference;
 public RotationConsistencyComparison(RotationConsistencyStatistics first,RotationConsistencyStatistics second){if(first==null||second==null)throw new IllegalArgumentException("Both statistics are required.");firstCount=first.getCount();secondCount=second.getCount();firstMean=first.getMean();secondMean=second.getMean();meanDifference=secondMean-firstMean;}
 public int getFirstCount(){return firstCount;}public int getSecondCount(){return secondCount;}public double getFirstMean(){return firstMean;}public double getSecondMean(){return secondMean;}public double getMeanDifference(){return meanDifference;}
}
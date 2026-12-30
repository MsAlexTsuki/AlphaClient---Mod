package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
public final class RotationComparison {
 private final int beforeCount,afterCount;private final double beforeMean,afterMean;
 public RotationComparison(RotationStatistics before,RotationStatistics after){beforeCount=before.getCount();afterCount=after.getCount();beforeMean=before.getMean();afterMean=after.getMean();}
 public int getBeforeCount(){return beforeCount;}public int getAfterCount(){return afterCount;}public double getMeanDelta(){return afterMean-beforeMean;}
}
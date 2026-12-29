package com.alpharip.staffmod.aimsmoothnessanalyzer; public final class AimSmoothnessMetrics {
 private final int count;private final double meanAbsDelta,meanAbsSecondDifference,deltaStdDev,minDelta,maxDelta;
 public AimSmoothnessMetrics(int c,double a,double b,double d,double e,double f){count=c;meanAbsDelta=a;meanAbsSecondDifference=b;deltaStdDev=d;minDelta=e;maxDelta=f;}
 public int getCount(){return count;}public double getMeanAbsDelta(){return meanAbsDelta;}public double getMeanAbsSecondDifference(){return meanAbsSecondDifference;}
 public double getDeltaStdDev(){return deltaStdDev;}public double getMinDelta(){return minDelta;}public double getMaxDelta(){return maxDelta;}}
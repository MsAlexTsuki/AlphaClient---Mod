package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
/** Descriptive statistics for a finite set of observations. */
public final class AccelerationStatistics {
 private final int count;private final double min,max,average,variance,stdDev;
 public AccelerationStatistics(double[] values){
  if(values==null)throw new IllegalArgumentException("Values required");count=values.length;
  if(count==0){min=max=average=variance=stdDev=0.0D;return;}
  double lo=Double.POSITIVE_INFINITY,hi=Double.NEGATIVE_INFINITY,mean=0,m2=0;int n=0;
  for(double x:values){if(Double.isNaN(x)||Double.isInfinite(x))continue;n++;lo=Math.min(lo,x);hi=Math.max(hi,x);double d=x-mean;mean+=d/n;m2+=d*(x-mean);}
  if(n==0){min=max=average=variance=stdDev=0.0D;}else{min=lo;max=hi;average=mean;variance=n>1?m2/(n-1):0.0D;stdDev=Math.sqrt(variance);}
 }
 public int getCount(){return count;}public double getMin(){return min;}public double getMax(){return max;}public double getAverage(){return average;}
 public double getVariance(){return variance;}public double getStandardDeviation(){return stdDev;}
}

package com.alpharip.staffmod.Prototypes.anticheat_clientside.StrafePatternAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Descriptive statistics for the accepted scalar observations. */
public final class StrafePatternStatistics {
 private final int count;private final double min,max,mean,median,variance,standardDeviation;
 public StrafePatternStatistics(List<Double> values){count=values.size();if(values.isEmpty()){min=max=mean=median=variance=standardDeviation=0.0D;return;}double lo=Double.POSITIVE_INFINITY,hi=Double.NEGATIVE_INFINITY,sum=0;List<Double> sorted=new ArrayList<Double>(values);for(double v:values){lo=Math.min(lo,v);hi=Math.max(hi,v);sum+=v;}Collections.sort(sorted);min=lo;max=hi;mean=sum/count;int m=count/2;median=count%2==1?sorted.get(m):(sorted.get(m-1)+sorted.get(m))/2.0D;double squared=0;for(double v:values){double d=v-mean;squared+=d*d;}variance=squared/count;standardDeviation=Math.sqrt(variance);}
 public int getCount(){return count;}public double getMin(){return min;}public double getMax(){return max;}public double getMean(){return mean;}public double getMedian(){return median;}public double getVariance(){return variance;}public double getStandardDeviation(){return standardDeviation;}public double getRange(){return count==0?0.0D:max-min;}
}
package com.alpharip.staffmod.Prototypes.anticheat_clientside.SlimeMovementAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Descriptive statistics; no physical unit or domain meaning is implied. */
public final class SlimeMovementStatistics {
 private final int count;private final double min,max,mean,median,variance,stddev;
 public SlimeMovementStatistics(List<SlimeMovementSample> samples){
  count=samples.size();if(samples.isEmpty()){min=max=mean=median=variance=stddev=0.0D;return;}
  List<Double> sorted=new ArrayList<Double>();double sum=0.0D;double lo=Double.POSITIVE_INFINITY,hi=Double.NEGATIVE_INFINITY;
  for(SlimeMovementSample s:samples){double v=s.getValue();sorted.add(v);sum+=v;if(v<lo)lo=v;if(v>hi)hi=v;}
  Collections.sort(sorted);min=lo;max=hi;mean=sum/count;int mid=count/2;median=count%2==1?sorted.get(mid):(sorted.get(mid-1)+sorted.get(mid))/2.0D;
  double squared=0.0D;for(Double v:sorted){double d=v-mean;squared+=d*d;}variance=squared/count;stddev=Math.sqrt(variance);
 }
 public int getCount(){return count;}public double getMin(){return min;}public double getMax(){return max;}public double getMean(){return mean;}
 public double getMedian(){return median;}public double getPopulationVariance(){return variance;}public double getPopulationStandardDeviation(){return stddev;}public double getRange(){return count==0?0.0D:max-min;}
}
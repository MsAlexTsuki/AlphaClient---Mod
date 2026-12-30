package com.alpharip.staffmod.Prototypes.anticheat_clientside.SpeedAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Descriptive statistics for calculated interval speeds. */
public final class SpeedStatistics {
 private final int count;private final double min,max,mean,median;
 public SpeedStatistics(List<SpeedMeasurement> values){count=values.size();if(values.isEmpty()){min=max=mean=median=0.0D;return;}List<Double>s=new ArrayList<Double>();double sum=0,lo=Double.POSITIVE_INFINITY,hi=Double.NEGATIVE_INFINITY;for(SpeedMeasurement v:values){double x=v.getSpeedBlocksPerSecond();s.add(x);sum+=x;if(x<lo)lo=x;if(x>hi)hi=x;}Collections.sort(s);min=lo;max=hi;mean=sum/count;int m=count/2;median=count%2==1?s.get(m):(s.get(m-1)+s.get(m))/2.0D;}
 public int getCount(){return count;}public double getMin(){return min;}public double getMax(){return max;}public double getMean(){return mean;}public double getMedian(){return median;}public double getRange(){return count==0?0.0D:max-min;}
}
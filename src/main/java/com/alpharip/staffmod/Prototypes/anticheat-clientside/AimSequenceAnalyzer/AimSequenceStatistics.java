package com.alpharip.staffmod.aimsequenceanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Descriptive scalar statistics; standard deviation is population-based. */
public final class AimSequenceStatistics {
 private final int count;private final double min,max,mean,median,standardDeviation,range;
 private AimSequenceStatistics(int n,double min,double max,double mean,double median,double sd,double range){count=n;this.min=min;this.max=max;this.mean=mean;this.median=median;standardDeviation=sd;this.range=range;}
 public static AimSequenceStatistics calculate(List<AimSequencePoint> points){if(points==null||points.isEmpty())return new AimSequenceStatistics(0,0,0,0,0,0,0);List<Double> v=new ArrayList<Double>();double sum=0,min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY;for(AimSequencePoint point:points){double x=point.getValue();v.add(x);sum+=x;min=Math.min(min,x);max=Math.max(max,x);}Collections.sort(v);double mean=sum/v.size(),sq=0;for(Double x:v){double d=x-mean;sq+=d*d;}int n=v.size();double median=n%2==1?v.get(n/2):(v.get(n/2-1)+v.get(n/2))/2;return new AimSequenceStatistics(n,min,max,mean,median,Math.sqrt(sq/n),max-min);}
 public int getCount(){return count;}public double getMin(){return min;}public double getMax(){return max;}public double getMean(){return mean;}public double getMedian(){return median;}public double getStandardDeviation(){return standardDeviation;}public double getRange(){return range;}
}
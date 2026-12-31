package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Descriptive statistics for pairwise deceleration rates. */
public final class AimDecelerationStatistics {
 private final int count,decelerating,accelerating,steady;private final double minimum,maximum,mean,median,standardDeviation;
 private AimDecelerationStatistics(int c,int d,int a,int s,double min,double max,double mean,double median,double sd){count=c;decelerating=d;accelerating=a;steady=s;minimum=min;maximum=max;this.mean=mean;this.median=median;standardDeviation=sd;}
 public static AimDecelerationStatistics calculate(List<AimDecelerationObservation> observations){
  if(observations==null||observations.isEmpty())return new AimDecelerationStatistics(0,0,0,0,0,0,0,0,0);
  List<Double> values=new ArrayList<Double>();double min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY,sum=0,sq=0;int d=0,a=0,s=0;
  for(AimDecelerationObservation o:observations){double v=o.getDecelerationRate();values.add(v);min=Math.min(min,v);max=Math.max(max,v);sum+=v;
   if(o.getType()==AimDecelerationType.DECELERATING)d++;else if(o.getType()==AimDecelerationType.ACCELERATING)a++;else s++;}
  double mean=sum/values.size();for(Double v:values){double x=v-mean;sq+=x*x;}Collections.sort(values);int n=values.size();
  double median=n%2==1?values.get(n/2):(values.get(n/2-1)/2.0D+values.get(n/2)/2.0D);
  return new AimDecelerationStatistics(n,d,a,s,min,max,mean,median,n>1?Math.sqrt(sq/(n-1)):0);
 }
 public int getCount(){return count;}public int getDeceleratingCount(){return decelerating;}public int getAcceleratingCount(){return accelerating;}public int getSteadyCount(){return steady;}
 public double getMinimum(){return minimum;}public double getMaximum(){return maximum;}public double getMean(){return mean;}public double getMedian(){return median;}public double getStandardDeviation(){return standardDeviation;}
}
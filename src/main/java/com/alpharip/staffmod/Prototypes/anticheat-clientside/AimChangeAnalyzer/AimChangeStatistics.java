package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
import java.util.Collections; import java.util.ArrayList; import java.util.List;
/** Descriptive statistics over finite scalar observations. */
public final class AimChangeStatistics {
 private final int count,positiveCount,negativeCount,zeroCount; private final double minimum,maximum,mean,median,standardDeviation,meanAbsoluteMagnitude;
 private AimChangeStatistics(int count,int positive,int negative,int zero,double min,double max,double mean,double median,double sd,double absMean){this.count=count;positiveCount=positive;negativeCount=negative;zeroCount=zero;minimum=min;maximum=max;this.mean=mean;this.median=median;standardDeviation=sd;meanAbsoluteMagnitude=absMean;}
 public static AimChangeStatistics calculate(List<AimChangeSample> samples){
  if(samples==null||samples.isEmpty())return new AimChangeStatistics(0,0,0,0,0,0,0,0,0,0);
  List<Double> values=new ArrayList<Double>();double min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY,sum=0,abs=0,sq=0;int pos=0,neg=0,zero=0;
  for(AimChangeSample s:samples){double v=s.getValue();values.add(v);min=Math.min(min,v);max=Math.max(max,v);sum+=v;abs+=Math.abs(v);if(v>0)pos++;else if(v<0)neg++;else zero++;}
  double mean=sum/values.size();for(Double v:values){double d=v-mean;sq+=d*d;}Collections.sort(values);
  int n=values.size();double median=n%2==1?values.get(n/2):(values.get(n/2-1)/2.0D+values.get(n/2)/2.0D);
  return new AimChangeStatistics(n,pos,neg,zero,min,max,mean,median,n>1?Math.sqrt(sq/(n-1)):0,abs/n);
 }
 public int getCount(){return count;} public int getPositiveCount(){return positiveCount;} public int getNegativeCount(){return negativeCount;} public int getZeroCount(){return zeroCount;}
 public double getMinimum(){return minimum;} public double getMaximum(){return maximum;} public double getMean(){return mean;} public double getMedian(){return median;}
 public double getStandardDeviation(){return standardDeviation;} public double getMeanAbsoluteMagnitude(){return meanAbsoluteMagnitude;}
}
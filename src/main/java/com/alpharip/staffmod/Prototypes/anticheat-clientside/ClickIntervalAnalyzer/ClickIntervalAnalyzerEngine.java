package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
public final class ClickIntervalAnalyzerEngine {
 public ClickIntervalAnalysis analyze(ClickIntervalSession session,ClickIntervalSettings settings,long analyzedAtMillis){
  List<Long> times=session.getTimestamps();List<ClickIntervalSample> samples=new ArrayList<ClickIntervalSample>();List<Double> durations=new ArrayList<Double>();
  long elapsed=times.get(times.size()-1).longValue()-times.get(0).longValue();
  for(int i=0;i<times.size()-1;i++){long start=times.get(i).longValue(),end=times.get(i+1).longValue();samples.add(new ClickIntervalSample(i,start,end));durations.add(Double.valueOf((double)(end-start)));}
  List<Double> sorted=new ArrayList<Double>(durations);Collections.sort(sorted);int n=sorted.size();
  double min=sorted.get(0).doubleValue(),max=sorted.get(n-1).doubleValue(),mean=mean(sorted),median=percentile(sorted,0.5D),variance=0.0D;
  for(Double d:sorted){double delta=d.doubleValue()-mean;variance+=delta*delta;}variance/=n;
  double sd=Math.sqrt(variance),cv=mean==0.0D?0.0D:sd/mean;List<Double> deviations=new ArrayList<Double>();
  for(Double d:sorted)deviations.add(Double.valueOf(Math.abs(d.doubleValue()-median)));Collections.sort(deviations);
  ClickIntervalStatistics stats=new ClickIntervalStatistics(n,min,max,mean,median,sd,cv,percentile(deviations,0.5D),mean==0.0D?0.0D:1000.0D/mean);
  ClickIntervalQuantiles q=new ClickIntervalQuantiles(min,percentile(sorted,0.25D),median,percentile(sorted,0.75D),max);
  return new ClickIntervalAnalysis(session.getId(),times.size(),elapsed,analyzedAtMillis,samples,stats,q,histogram(sorted,settings.getHistogramBuckets(),min,max),outliers(durations,q),windows(durations,settings.getWindowSize()),trend(windows(durations,settings.getWindowSize())));
 }
 private double mean(List<Double> values){double sum=0.0D;for(Double v:values)sum+=v.doubleValue();return sum/values.size();}
 private double percentile(List<Double> sorted,double p){if(sorted.isEmpty())return 0.0D;double index=p*(sorted.size()-1);int low=(int)Math.floor(index),high=(int)Math.ceil(index);if(low==high)return sorted.get(low).doubleValue();double f=index-low;return sorted.get(low).doubleValue()+(sorted.get(high).doubleValue()-sorted.get(low).doubleValue())*f;}
 private ClickIntervalHistogram histogram(List<Double> values,int count,double min,double max){
  int[] counts=new int[count];double width=max-min;for(Double value:values){int bucket=width==0.0D?0:(int)((value.doubleValue()-min)/width*count);if(bucket>=count)bucket=count-1;if(bucket<0)bucket=0;counts[bucket]++;}
  List<ClickIntervalBucket> result=new ArrayList<ClickIntervalBucket>();for(int i=0;i<count;i++){double lower=width==0.0D?min:min+width*i/count,upper=width==0.0D?max:min+width*(i+1)/count;result.add(new ClickIntervalBucket(lower,upper,counts[i],i==count-1));}return new ClickIntervalHistogram(result);
 }
 private ClickIntervalOutlierAnalysis outliers(List<Double> values,ClickIntervalQuantiles q){
  double iqr=q.getInterquartileRange(),low=q.getFirstQuartile()-1.5D*iqr,high=q.getThirdQuartile()+1.5D*iqr;List<ClickIntervalOutlier> found=new ArrayList<ClickIntervalOutlier>();
  for(int i=0;i<values.size();i++){double v=values.get(i).doubleValue();if(v<low||v>high)found.add(new ClickIntervalOutlier(i,v));}return new ClickIntervalOutlierAnalysis(low,high,found);
 }
 private List<ClickIntervalWindow> windows(List<Double> values,int size){
  List<ClickIntervalWindow> result=new ArrayList<ClickIntervalWindow>();for(int start=0;start<values.size();start+=size){int end=Math.min(values.size(),start+size);double sum=0.0D;for(int i=start;i<end;i++)sum+=values.get(i).doubleValue();result.add(new ClickIntervalWindow(start,end-start,sum/(end-start)));}return result;
 }
 private ClickIntervalTrend trend(List<ClickIntervalWindow> windows){
  if(windows.size()<2)return new ClickIntervalTrend(ClickIntervalTrend.Direction.INSUFFICIENT_DATA,0.0D,0.0D);
  int split=windows.size()/2;double first=0.0D,second=0.0D;for(int i=0;i<split;i++)first+=windows.get(i).getMeanMillis();for(int i=split;i<windows.size();i++)second+=windows.get(i).getMeanMillis();
  first/=split;second/=(windows.size()-split);double epsilon=Math.max(1.0D,Math.abs(first)*0.05D);
  ClickIntervalTrend.Direction direction=Math.abs(second-first)<=epsilon?ClickIntervalTrend.Direction.STABLE:(second>first?ClickIntervalTrend.Direction.INCREASING:ClickIntervalTrend.Direction.DECREASING);
  return new ClickIntervalTrend(direction,first,second);
 }
}
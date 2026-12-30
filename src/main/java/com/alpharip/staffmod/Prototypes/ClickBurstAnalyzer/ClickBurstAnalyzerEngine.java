package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List; import java.util.Map; import java.util.TreeMap;
/** Computes aggregate timing statistics, timeline buckets and qualifying burst windows. */
public final class ClickBurstAnalyzerEngine {
 private final ClickBurstDetector detector=new ClickBurstDetector();
 public ClickBurstAnalysis analyze(ClickBurstSession session,ClickBurstSettings cfg){
  List<Long> t=session.getTimestamps(),ints=new ArrayList<Long>();for(int i=1;i<t.size();i++)ints.add(Long.valueOf(t.get(i).longValue()-t.get(i-1).longValue()));
  long elapsed=t.size()<2?0L:t.get(t.size()-1).longValue()-t.get(0).longValue();double cps=elapsed<=0L||t.size()<2?0.0D:(t.size()-1)*1000.0D/elapsed;
  return new ClickBurstAnalysis(session.getId(),new ClickBurstStatistics(t.size(),ints.size(),elapsed,cps),intervalStats(ints),detector.detect(t,cfg),distribution(t,cfg.getWindowMillis()));
 }
 private ClickBurstIntervalStatistics intervalStats(List<Long> values){
  if(values.isEmpty())return new ClickBurstIntervalStatistics(0,0L,0L,0.0D,0.0D,0.0D);
  List<Long> sorted=new ArrayList<Long>(values);Collections.sort(sorted);long min=sorted.get(0),max=sorted.get(sorted.size()-1);double sum=0.0D;for(Long v:values)sum+=v.longValue();double mean=sum/values.size();
  double median=sorted.size()%2==1?sorted.get(sorted.size()/2).longValue():(sorted.get(sorted.size()/2-1).longValue()+sorted.get(sorted.size()/2).longValue())/2.0D;
  double variance=0.0D;for(Long v:values){double d=v.longValue()-mean;variance+=d*d;}
  return new ClickBurstIntervalStatistics(values.size(),min,max,mean,median,Math.sqrt(variance/values.size()));
 }
 private ClickBurstDistribution distribution(List<Long> times,long width){
  TreeMap<Long,Integer> counts=new TreeMap<Long,Integer>();if(!times.isEmpty()){long origin=times.get(0).longValue();for(Long t:times){long start=origin+((t.longValue()-origin)/width)*width;Integer old=counts.get(Long.valueOf(start));counts.put(Long.valueOf(start),Integer.valueOf(old==null?1:old+1));}}
  List<ClickBurstDistributionBucket> out=new ArrayList<ClickBurstDistributionBucket>();for(Map.Entry<Long,Integer> e:counts.entrySet())out.add(new ClickBurstDistributionBucket(e.getKey(),e.getKey()+width,e.getValue()));return new ClickBurstDistribution(out);
 }
}

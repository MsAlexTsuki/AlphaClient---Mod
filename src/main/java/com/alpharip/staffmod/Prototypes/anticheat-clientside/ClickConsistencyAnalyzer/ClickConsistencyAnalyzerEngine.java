package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Computes descriptive session, interval, histogram and rolling-window metrics. */
public final class ClickConsistencyAnalyzerEngine {
 private final ClickConsistencyChangeDetector changeDetector=new ClickConsistencyChangeDetector();
 public ClickConsistencyAnalysis analyze(ClickConsistencySession session,ClickConsistencySettings cfg){
  List<Long> t=session.getTimestamps();List<ClickIntervalSample> samples=new ArrayList<ClickIntervalSample>();List<Long> durations=new ArrayList<Long>();
  for(int i=1;i<t.size();i++){long d=t.get(i).longValue()-t.get(i-1).longValue();samples.add(new ClickIntervalSample(i-1,i,d));durations.add(Long.valueOf(d));}
  long elapsed=t.size()<2?0L:t.get(t.size()-1).longValue()-t.get(0).longValue();double cps=elapsed<=0L||t.size()<2?0.0D:(t.size()-1)*1000.0D/elapsed;
  ClickIntervalStatistics stats=intervalStatistics(durations);ClickConsistencyStatistics sessionStats=new ClickConsistencyStatistics(t.size(),durations.size(),elapsed,cps);
  ClickConsistencyBand band=band(stats);double score=stats.getCount()<2?0.0D:100.0D/(1.0D+stats.getCoefficientOfVariation());
  List<ClickConsistencyWindow>windows=windows(samples,t,cfg.getWindowIntervals(),cfg.getMinimumWindowIntervals());
  List<ClickConsistencyChange>changes=changeDetector.detect(windows,cfg.getChangeThreshold());
  return new ClickConsistencyAnalysis(session.getId(),sessionStats,stats,new ClickConsistencyScore(score,band),windows,changes,distribution(durations));
 }
 private ClickIntervalStatistics intervalStatistics(List<Long> values){
  if(values.isEmpty())return new ClickIntervalStatistics(0,0L,0L,0.0D,0.0D,0.0D,0.0D,0.0D);
  List<Long>s=new ArrayList<Long>(values);Collections.sort(s);long min=s.get(0),max=s.get(s.size()-1);double sum=0.0D;for(Long v:values)sum+=v.longValue();double mean=sum/values.size();
  double median=median(s);List<Double> deviations=new ArrayList<Double>();for(Long v:values)deviations.add(Double.valueOf(Math.abs(v.longValue()-median)));Collections.sort(deviations);double mad=medianDouble(deviations);
  double variance=0.0D;for(Long v:values){double delta=v.longValue()-mean;variance+=delta*delta;}double sd=Math.sqrt(variance/values.size());double cv=mean<=0.0D?0.0D:sd/mean;
  return new ClickIntervalStatistics(values.size(),min,max,mean,median,sd,cv,mad);
 }
 private double median(List<Long>s){int n=s.size();return n%2==1?s.get(n/2).longValue():(s.get(n/2-1).longValue()+s.get(n/2).longValue())/2.0D;}
 private double medianDouble(List<Double>s){int n=s.size();return n%2==1?s.get(n/2).doubleValue():(s.get(n/2-1).doubleValue()+s.get(n/2).doubleValue())/2.0D;}
 private ClickConsistencyBand band(ClickIntervalStatistics s){if(s.getCount()<2)return ClickConsistencyBand.INSUFFICIENT_DATA;double cv=s.getCoefficientOfVariation();return cv<=0.10D?ClickConsistencyBand.LOW_VARIABILITY:cv<=0.30D?ClickConsistencyBand.MODERATE_VARIABILITY:ClickConsistencyBand.HIGH_VARIABILITY;}
 private List<ClickConsistencyWindow>windows(List<ClickIntervalSample> samples,List<Long> timestamps,int width,int min){
  List<ClickConsistencyWindow>out=new ArrayList<ClickConsistencyWindow>();
  for(int start=0;start+min<=samples.size();start+=width){
   int end=Math.min(samples.size(),start+width);if(end-start<min)continue;double sum=0.0D;List<Long>v=new ArrayList<Long>();
   for(int i=start;i<end;i++){long d=samples.get(i).getDurationMillis();sum+=d;v.add(Long.valueOf(d));}
   double mean=sum/v.size(),variance=0.0D;for(Long d:v){double delta=d.longValue()-mean;variance+=delta*delta;}double cv=mean<=0.0D?0.0D:Math.sqrt(variance/v.size())/mean;
   long startTime=timestamps.get(start).longValue(),endTime=timestamps.get(end).longValue();
   out.add(new ClickConsistencyWindow(start,end-1,end-start,startTime,endTime,mean,cv));
  }return out;
 }
 private ClickIntervalDistribution distribution(List<Long> durations){
  long[] upper={49L,74L,99L,124L,149L,199L,249L,Long.MAX_VALUE};int[] counts=new int[upper.length];
  for(Long v:durations){long d=v.longValue();for(int i=0;i<upper.length;i++)if(d<=upper[i]){counts[i]++;break;}}
  List<ClickIntervalDistributionBucket>out=new ArrayList<ClickIntervalDistributionBucket>();long lower=0L;
  for(int i=0;i<upper.length;i++){if(counts[i]>0)out.add(new ClickIntervalDistributionBucket(lower,upper[i],counts[i]));if(upper[i]!=Long.MAX_VALUE)lower=upper[i]+1L;}
  return new ClickIntervalDistribution(out);
 }
}
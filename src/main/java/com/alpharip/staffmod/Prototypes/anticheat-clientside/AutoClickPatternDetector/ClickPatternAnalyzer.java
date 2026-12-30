package com.alpharip.staffmod.autoclickpatterndetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Calculates mean, median, population deviation, CV and burst-aware classification. */
public final class ClickPatternAnalyzer{
 public ClickPatternAnalysis analyze(List<Long> times,ClickPatternSettings s){List<Long> v=new ArrayList<Long>();for(int i=1;i<times.size();i++)v.add(times.get(i)-times.get(i-1));
  if(v.isEmpty())return new ClickPatternAnalysis(v,Collections.<ClickBurst>emptyList(),new ClickPatternStatistics(0,0,0,0,0,0,0),ClickPatternClassification.INSUFFICIENT_DATA);
  long min=Long.MAX_VALUE,max=Long.MIN_VALUE;double sum=0;for(Long x:v){min=Math.min(min,x);max=Math.max(max,x);sum+=x;}double mean=sum/v.size();
  List<Long> sorted=new ArrayList<Long>(v);Collections.sort(sorted);int m=sorted.size()/2;double median=sorted.size()%2==0?(sorted.get(m-1)+sorted.get(m))/2.0D:sorted.get(m);
  double sq=0;for(Long x:v){double d=x-mean;sq+=d*d;}double sd=Math.sqrt(sq/v.size()),cv=mean==0?0:sd/mean;
  List<ClickBurst> bursts=new ClickBurstDetector().detect(v,s.getBurstThresholdMillis());
  ClickPatternClassification c=times.size()<s.getMinimumSamples()?ClickPatternClassification.INSUFFICIENT_DATA:!bursts.isEmpty()?ClickPatternClassification.BURSTY_TIMING:cv<=s.getConsistencyThreshold()?ClickPatternClassification.CONSISTENT_TIMING:ClickPatternClassification.IRREGULAR_TIMING;
  return new ClickPatternAnalysis(v,bursts,new ClickPatternStatistics(v.size(),min,max,mean,median,sd,cv),c);
 }
}
package com.alpharip.staffmod.averagecombatcps;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Aggregates session samples without weighting short sessions equally in overall CPS. */
public final class CombatCpsAggregator{
 public CombatCpsStatistics aggregate(List<CombatCpsSample> samples){
  long clicks=0,duration=0,minClicks=Long.MAX_VALUE,maxClicks=Long.MIN_VALUE;double sum=0,minCps=Double.POSITIVE_INFINITY,maxCps=Double.NEGATIVE_INFINITY;List<Double> cps=new ArrayList<Double>();
  for(CombatCpsSample s:samples){clicks+=s.getClickCount();duration+=s.getDurationMillis();minClicks=Math.min(minClicks,s.getClickCount());maxClicks=Math.max(maxClicks,s.getClickCount());double value=s.getAverageCps();sum+=value;minCps=Math.min(minCps,value);maxCps=Math.max(maxCps,value);cps.add(value);}
  Collections.sort(cps);int n=cps.size();double median=n==0?0:n%2==1?cps.get(n/2):(cps.get(n/2-1)+cps.get(n/2))/2.0D;
  return new CombatCpsStatistics(n,clicks,duration,n==0?0:minClicks,n==0?0:maxClicks,duration<=0?0:clicks*1000.0D/duration,n==0?0:sum/n,median,n==0?0:minCps,n==0?0:maxCps);
 }
}
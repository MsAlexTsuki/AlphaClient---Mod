package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
import java.util.ArrayList;import java.util.Collections;import java.util.Comparator;import java.util.List;import java.util.Map;import java.util.TreeMap;
/** Computes distribution statistics and exact-value frequencies without changing source order. */
public final class MovementPatternAnalysisEngine {
 public MovementPatternProfile analyze(MovementPatternSnapshot snapshot,MovementPatternSettings settings){
  List<Double> sorted=new ArrayList<Double>(snapshot.getValues());Collections.sort(sorted);int n=sorted.size();double sum=0,min=n==0?0:sorted.get(0),max=n==0?0:sorted.get(n-1);
  for(Double v:snapshot.getValues())sum+=v;double mean=n==0?0:sum/n,median=n==0?0:(n%2==1?sorted.get(n/2):(sorted.get(n/2-1)+sorted.get(n/2))/2.0D);
  double variance=0;for(Double v:snapshot.getValues()){double d=v-mean;variance+=d*d;}if(n>0)variance/=n;
  List<MovementPatternFrequency> frequencies=new ArrayList<MovementPatternFrequency>();
  if(settings.isIncludeFrequencies()){Map<Double,Integer> counts=new TreeMap<Double,Integer>(new Comparator<Double>(){public int compare(Double a,Double b){return Double.compare(a,b);}});
   for(Double v:snapshot.getValues()){Integer c=counts.get(v);counts.put(v,c==null?1:c+1);}for(Map.Entry<Double,Integer> e:counts.entrySet())frequencies.add(new MovementPatternFrequency(e.getKey(),e.getValue()));}
  MovementPatternStatistics stats=new MovementPatternStatistics(n,settings.isIncludeFrequencies()?frequencies.size():-1,sum,mean,min,max,median,variance,Math.sqrt(variance),frequencies);
  return new MovementPatternProfile(stats,sorted);
 }
}
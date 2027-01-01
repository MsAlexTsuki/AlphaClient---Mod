package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
import java.util.*;
public final class AccelerationSummary {
 private final int sampleCount,anomalyCount;private final AccelerationStatistics statistics;private final Map<AccelerationAnomalyType,Integer> anomalyCounts;
 public AccelerationSummary(List<AccelerationSample> samples,List<AccelerationAnomaly> anomalies){
  List<AccelerationSample>s=samples==null?Collections.<AccelerationSample>emptyList():samples;double[] values=new double[s.size()];for(int i=0;i<s.size();i++)values[i]=s.get(i).getValue();
  sampleCount=s.size();statistics=new AccelerationStatistics(values);Map<AccelerationAnomalyType,Integer> counts=new EnumMap<AccelerationAnomalyType,Integer>(AccelerationAnomalyType.class);
  if(anomalies!=null)for(AccelerationAnomaly a:anomalies)if(a!=null){Integer n=counts.get(a.getType());counts.put(a.getType(),n==null?1:n+1);}anomalyCounts=Collections.unmodifiableMap(counts);anomalyCount=anomalies==null?0:anomalies.size();
 }
 public int getSampleCount(){return sampleCount;}public int getAnomalyCount(){return anomalyCount;}public AccelerationStatistics getStatistics(){return statistics;}
 public int getAnomalyCount(AccelerationAnomalyType type){Integer n=anomalyCounts.get(type);return n==null?0:n;}
}

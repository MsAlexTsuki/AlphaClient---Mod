package com.alpharip.staffmod.Prototypes.AimAnalyzer;
import java.util.HashSet; import java.util.Set;
/** Aggregate counts for a supplied analysis result. */
public final class AimSummary {
 private final int sampleCount,intervalCount,anomalyCount,sourceCount;
 public AimSummary(AimAnalysisResult result){
  if(result==null){sampleCount=intervalCount=anomalyCount=sourceCount=0;return;}
  sampleCount=result.getSamples().size(); intervalCount=result.getDeltas().size(); anomalyCount=result.getAnomalies().size();
  Set<String> sources=new HashSet<String>(); for(AimSample sample:result.getSamples())sources.add(sample.getSourceId()); sourceCount=sources.size();
 }
 public int getSampleCount(){return sampleCount;} public int getIntervalCount(){return intervalCount;}
 public int getAnomalyCount(){return anomalyCount;} public int getSourceCount(){return sourceCount;}
}
package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
public final class AccelerationAnalysisResult {
 private final AccelerationStatistics statistics;private final AccelerationTrend trend;private final int sampleCount;private final long from,to;
 public AccelerationAnalysisResult(AccelerationStatistics s,AccelerationTrend t,int count,long from,long to){if(s==null||t==null||count<0)throw new IllegalArgumentException("Invalid analysis result");statistics=s;trend=t;sampleCount=count;this.from=from;this.to=to;}
 public AccelerationStatistics getStatistics(){return statistics;}public AccelerationTrend getTrend(){return trend;}public int getSampleCount(){return sampleCount;}public long getFrom(){return from;}public long getTo(){return to;}
}

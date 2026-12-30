package com.alpharip.staffmod.autoclickpatterndetector;
/** Factual sample counters and a diagnostic summary; no guilt/risk score. */
public final class ClickPatternEvidence{
 private final int timestamps,intervals,bursts;private final String summary;
 public ClickPatternEvidence(int t,int i,int b,String s){timestamps=t;intervals=i;bursts=b;summary=s==null?"":s;}
 public int getTimestampCount(){return timestamps;}public int getIntervalCount(){return intervals;}public int getBurstCount(){return bursts;}public String getSummary(){return summary;}
}
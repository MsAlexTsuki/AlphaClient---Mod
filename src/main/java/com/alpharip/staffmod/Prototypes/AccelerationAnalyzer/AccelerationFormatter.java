package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
public final class AccelerationFormatter {
 private AccelerationFormatter(){}
 public static String format(AccelerationAnalysisResult r){if(r==null)return "";AccelerationStatistics s=r.getStatistics();return "samples="+r.getSampleCount()+", min="+s.getMin()+", max="+s.getMax()+", average="+s.getAverage()+", stddev="+s.getStandardDeviation()+", trend="+r.getTrend();}
}

package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** Locale-neutral compact diagnostic formatter. */
public final class AimDecelerationFormatter {
 private AimDecelerationFormatter(){}
 public static String format(AimDecelerationAnalysisResult r){if(r==null)return "Aim deceleration analysis: no result";AimDecelerationStatistics s=r.getStatistics();
  return String.format(java.util.Locale.ROOT,"Deceleration pairs: %d | mean rate: %.4f | median rate: %.4f | min/max: %.4f/%.4f | decelerating: %d | accelerating: %d | anomalies: %d | trend: %s",
   s.getCount(),s.getMean(),s.getMedian(),s.getMinimum(),s.getMaximum(),s.getDeceleratingCount(),s.getAcceleratingCount(),r.getAnomalies().size(),r.getTrend().name());}
}
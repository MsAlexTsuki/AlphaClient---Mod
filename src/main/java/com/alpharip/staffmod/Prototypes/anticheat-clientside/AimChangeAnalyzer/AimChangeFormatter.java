package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** Locale-neutral compact summary for diagnostics or a future staff interface. */
public final class AimChangeFormatter {
 private AimChangeFormatter(){}
 public static String format(AimChangeAnalysisResult r){if(r==null)return "Aim change analysis: no result";AimChangeStatistics s=r.getStatistics();
  return String.format(java.util.Locale.ROOT,"Aim changes: %d | mean: %.4f | median: %.4f | range: %.4f..%.4f | positive: %d | negative: %d | spikes: %d | trend: %s",
   s.getCount(),s.getMean(),s.getMedian(),s.getMinimum(),s.getMaximum(),s.getPositiveCount(),s.getNegativeCount(),r.getAnomalies().size(),r.getTrend().name());}
}
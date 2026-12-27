package com.alpharip.staffmod.Prototypes.AimAnalyzer;
/** Compact, locale-neutral text formatting for diagnostics or a future staff panel. */
public final class AimFormatter {
 private AimFormatter(){}
 public static String format(AimAnalysisResult result){
  if(result==null)return "Aim analysis: no result";
  AimStatistics s=result.getStatistics();
  return String.format(java.util.Locale.ROOT,"Aim samples: %d | intervals: %d | mean speed: %.2f deg/s | max speed: %.2f deg/s | anomalies: %d | trend: %s",
   result.getSamples().size(),result.getDeltas().size(),s.getMean(),s.getMaximum(),result.getAnomalies().size(),result.getTrend().name());
 }
}
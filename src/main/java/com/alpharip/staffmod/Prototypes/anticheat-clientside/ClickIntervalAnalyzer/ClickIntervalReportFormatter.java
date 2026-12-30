package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.Locale;
public final class ClickIntervalReportFormatter {
 public String format(ClickIntervalAnalysis a){
  if(a==null)return "No click interval analysis is available.";ClickIntervalStatistics s=a.getStatistics();StringBuilder b=new StringBuilder();
  b.append("Click interval report: ").append(a.getSessionId()).append('\n');
  b.append("Timestamps: ").append(a.getTimestampCount()).append(" | Intervals: ").append(a.getIntervalCount()).append('\n');
  b.append("Elapsed: ").append(a.getTotalElapsedMillis()).append(" ms\n");
  b.append(String.format(Locale.ROOT,"Interval ms — min %.2f, mean %.2f, median %.2f, max %.2f, SD %.2f%n",s.getMinimumMillis(),s.getMeanMillis(),s.getMedianMillis(),s.getMaximumMillis(),s.getStandardDeviationMillis()));
  b.append(String.format(Locale.ROOT,"CV: %.4f | MAD: %.2f ms | Rate: %.2f events/s%n",s.getCoefficientOfVariation(),s.getMedianAbsoluteDeviationMillis(),s.getEventsPerSecond()));
  b.append("Tukey outliers: ").append(a.getOutliers().getOutliers().size()).append(" | Histogram buckets: ").append(a.getHistogram().getBuckets().size()).append('\n');
  b.append("Window trend: ").append(a.getTrend().getDirection());return b.toString();
 }
}
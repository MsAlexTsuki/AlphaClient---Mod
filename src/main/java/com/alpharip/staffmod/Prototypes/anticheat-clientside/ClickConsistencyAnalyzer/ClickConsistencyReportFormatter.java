package com.alpharip.staffmod.clickconsistencianalyzer;

/** Formats descriptive timing metrics without assigning intent or guilt. */
public final class ClickConsistencyReportFormatter {
 public String format(ClickConsistencyAnalysis a){
  if(a==null)return "No click-consistency analysis available.";ClickConsistencyStatistics s=a.getStatistics();ClickIntervalStatistics i=a.getIntervals();StringBuilder b=new StringBuilder();
  b.append("Click Consistency Analysis: ").append(a.getSessionId()).append('\n').append("Clicks: ").append(s.getClickCount()).append('\n')
   .append("Intervals: ").append(i.getCount()).append('\n').append("Elapsed (ms): ").append(s.getElapsedMillis()).append('\n')
   .append("Average CPS: ").append(s.getAverageCps()).append('\n').append("Mean interval (ms): ").append(i.getMeanMillis()).append('\n')
   .append("Median interval (ms): ").append(i.getMedianMillis()).append('\n').append("Interval standard deviation (ms): ").append(i.getStandardDeviationMillis()).append('\n')
   .append("Coefficient of variation: ").append(i.getCoefficientOfVariation()).append('\n').append("Median absolute deviation (ms): ").append(i.getMedianAbsoluteDeviationMillis()).append('\n')
   .append("Descriptive consistency index: ").append(a.getScore().getValue()).append("/100 (").append(a.getScore().getBand()).append(")\n")
   .append("Rolling windows: ").append(a.getWindows().size()).append('\n').append("Detected window-to-window changes: ").append(a.getChanges().size()).append('\n')
   .append("Interpretation: timing description only; not evidence of cheating.");
  return b.toString();
 }
}

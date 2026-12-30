package com.alpharip.staffmod.clickburstanalyzer;

/** Plain-text report formatter for diagnostic output. */
public final class ClickBurstReportFormatter {
 public String format(ClickBurstAnalysis a){
  if(a==null)return "No click-burst analysis available."; ClickBurstStatistics s=a.getStatistics();ClickBurstDetection d=a.getDetection();StringBuilder b=new StringBuilder();
  b.append("Click Burst Analysis: ").append(a.getSessionId()).append('\n').append("Clicks: ").append(s.getClickCount()).append('\n')
   .append("Elapsed (ms): ").append(s.getElapsedMillis()).append('\n').append("Average CPS: ").append(s.getAverageCps()).append('\n')
   .append("Intervals: ").append(a.getIntervals().getCount()).append('\n').append("Burst windows: ").append(d.getBurstCount()).append('\n');
  for(ClickBurstWindow w:d.getWindows())b.append(" - samples ").append(w.getStartIndex()).append("-").append(w.getEndIndex()).append(": ").append(w.getClickCount()).append(" clicks, ").append(w.getCps()).append(" CPS\n");
  return b.append("Interpretation: descriptive timing only; not a cheat verdict.").toString();
 }
}

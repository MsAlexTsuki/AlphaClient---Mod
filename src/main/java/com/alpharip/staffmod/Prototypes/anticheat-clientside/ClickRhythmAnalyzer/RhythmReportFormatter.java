package com.alpharip.staffmod.clickrhythmanalyzer;
/** Readable plain-text report; it never emits a cheat verdict. */
public final class RhythmReportFormatter {
 public String format(RhythmResult r){
  if(r==null)return "No rhythm result supplied.";
  StringBuilder b=new StringBuilder();
  b.append("Click Rhythm Analysis\nStatus: ").append(r.getCode()).append(" — ").append(r.getMessage()).append('\n');
  if(r.getValidation()!=null)for(RhythmValidationIssue i:r.getValidation().getIssues())b.append("- ").append(i).append('\n');
  RhythmAnalysis a=r.getAnalysis();if(a==null)return b.toString();
  RhythmStatistics s=a.getStatistics();RhythmPatternSummary p=a.getPattern();
  b.append("Session: ").append(a.getSessionId()).append('\n')
   .append("Timestamps: ").append(a.getTimestampCount()).append('\n')
   .append("Intervals: ").append(s.getCount()).append('\n')
   .append("Elapsed: ").append(a.getElapsedMillis()).append(" ms\n")
   .append("Mean / median interval: ").append(s.getMean()).append(" / ").append(s.getMedian()).append(" ms\n")
   .append("Standard deviation: ").append(s.getStandardDeviation()).append(" ms\n")
   .append("Coefficient of variation: ").append(s.getCoefficientOfVariation()).append('\n')
   .append("Descriptive rate: ").append(s.getRatePerSecond()).append(" intervals/s\n")
   .append("Pattern classes (short / on-beat / long): ").append(p.getShortCount()).append(" / ").append(p.getOnBeatCount()).append(" / ").append(p.getLongCount()).append('\n')
   .append("Repeated adjacent classes: ").append(p.getRepeatedAdjacentPairs()).append('\n')
   .append("Window trend: ").append(a.getTrend().getDirection()).append('\n')
   .append("Histogram buckets: ").append(a.getHistogram().getBuckets().size()).append('\n')
   .append("Note: descriptive statistics only; no automation or misconduct verdict is produced.\n");
  return b.toString();
 }
}

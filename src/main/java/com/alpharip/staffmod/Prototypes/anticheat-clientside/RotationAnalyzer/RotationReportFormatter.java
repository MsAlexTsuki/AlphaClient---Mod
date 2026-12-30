package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
public final class RotationReportFormatter {
 public String format(RotationAnalysisResult r){
  if(r==null)return "Rotation analysis: no result.";
  StringBuilder b=new StringBuilder("Rotation analysis\n");
  b.append("Valid: ").append(r.getValidation().isValid()).append('\n');
  for(RotationValidationIssue i:r.getValidation().getIssues())b.append("Issue ").append(i.getCode()).append(" at sample ").append(i.getSampleIndex()).append(": ").append(i.getMessage()).append('\n');
  RotationStatistics s=r.getStatistics();b.append("Samples: ").append(s.getCount()).append('\n').append("Magnitude min/mean/median/P95/max: ").append(s.getMinimum()).append(" / ").append(s.getMean()).append(" / ").append(s.getMedian()).append(" / ").append(s.getP95()).append(" / ").append(s.getMaximum()).append('\n').append("Above configured magnitude limit: ").append(r.getOverLimitCount()).append('\n').append("These are descriptive comparisons, not evidence of cheating.");
  return b.toString();
 }
}
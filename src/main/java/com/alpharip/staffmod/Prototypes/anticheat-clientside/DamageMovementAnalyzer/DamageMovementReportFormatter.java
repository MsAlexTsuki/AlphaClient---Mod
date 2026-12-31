package com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer;
/** Formats analysis data without assigning a cheat verdict. */
public final class DamageMovementReportFormatter {
 public String format(DamageMovementAnalysis a){
  if(a==null)return "Damage/movement analysis: unavailable";StringBuilder b=new StringBuilder("Damage/movement numeric observation analysis\nValid: ").append(a.isValid()).append('\n');
  if(!a.isValid()&&a.getValidation()!=null)for(String issue:a.getValidation().getIssues())b.append("- Validation: ").append(issue).append('\n');
  if(a.getStatistics()!=null){DamageMovementStatistics s=a.getStatistics();b.append("Samples: ").append(s.getCount()).append('\n').append("Trend: ").append(a.getTrend()).append('\n').append("Minimum / maximum: ").append(s.getMin()).append(" / ").append(s.getMax()).append('\n').append("Mean / median / standard deviation: ").append(s.getMean()).append(" / ").append(s.getMedian()).append(" / ").append(s.getStandardDeviation()).append('\n').append("Positive / negative / unchanged changes: ").append(s.getPositiveChanges()).append(" / ").append(s.getNegativeChanges()).append(" / ").append(s.getUnchangedChanges()).append('\n').append("Significant changes: ").append(s.getSignificantChanges()).append('\n').append("Total / mean absolute change: ").append(s.getTotalChange()).append(" / ").append(s.getMeanAbsoluteChange()).append('\n');}
  return b.append("Interpretation: generic numeric sequence statistics only; no damage or movement event semantics are inferred and no cheat verdict is produced.").toString();
 }
}

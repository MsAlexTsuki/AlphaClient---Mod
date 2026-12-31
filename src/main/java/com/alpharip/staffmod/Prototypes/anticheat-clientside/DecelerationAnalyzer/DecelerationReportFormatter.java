package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
/** Formats descriptive results without inferring physical deceleration or cheat behavior. */
public final class DecelerationReportFormatter {
 public String format(DecelerationAnalysis a){
  if(a==null)return "Deceleration analysis: unavailable";
  StringBuilder b=new StringBuilder("Deceleration observation sequence report\nValid: ").append(a.isValid()).append('\n');
  if(!a.isValid()&&a.getValidation()!=null)for(String issue:a.getValidation().getIssues())b.append("- Validation: ").append(issue).append('\n');
  if(a.getStatistics()!=null){DecelerationStatistics s=a.getStatistics();b.append("Observations: ").append(s.getCount()).append('\n').append("Sequence trend: ").append(a.getTrend()).append('\n').append("Minimum / maximum: ").append(s.getMin()).append(" / ").append(s.getMax()).append('\n').append("Mean observation: ").append(s.getMean()).append('\n').append("Decrease / increase / unchanged steps: ").append(s.getDecreases()).append(" / ").append(s.getIncreases()).append(" / ").append(s.getUnchanged()).append('\n').append("Significant decreases: ").append(s.getSignificantDecreases()).append('\n').append("Total / mean change per sample: ").append(s.getTotalChange()).append(" / ").append(s.getMeanChange()).append('\n').append("Mean absolute change: ").append(s.getMeanAbsoluteChange()).append('\n').append("Mean second discrete difference: ").append(s.getMeanSecondDifference()).append('\n').append("Largest single decrease: ").append(s.getLargestDecrease()).append('\n');}
  return b.append("Interpretation: values are caller-supplied and unit-agnostic. Differences are per sample index, not per unit of time. This report does not establish physical deceleration or a cheat verdict.").toString();
 }
}

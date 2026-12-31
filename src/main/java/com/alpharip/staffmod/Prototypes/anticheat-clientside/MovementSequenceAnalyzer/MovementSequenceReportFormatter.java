package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
/** Formats descriptive sequence statistics without assigning movement semantics. */
public final class MovementSequenceReportFormatter {
 public String format(MovementSequenceAnalysisResult result){
  if(result==null)return "Movement sequence analysis: no result.";StringBuilder b=new StringBuilder("Movement sequence analysis\n");
  b.append("Validation: ").append(result.getValidation()==null?"unavailable":result.getValidation().isValid()?"valid":"invalid").append('\n');
  if(result.getValidation()!=null)for(String issue:result.getValidation().getIssues())b.append("- ").append(issue).append('\n');
  if(!result.hasStatistics())return b.append("Statistics unavailable.\n").toString();MovementSequenceStatistics s=result.getStatistics();
  b.append("Samples: ").append(s.getCount()).append('\n').append("Negative/zero/positive: ").append(s.getNegativeCount()).append('/').append(s.getZeroCount()).append('/').append(s.getPositiveCount()).append('\n')
   .append("Mean/min/max/median: ").append(s.getMean()).append('/').append(s.getMinimum()).append('/').append(s.getMaximum()).append('/').append(s.getMedian()).append('\n')
   .append("Population standard deviation: ").append(s.getPopulationStandardDeviation()).append('\n').append("Rising/falling/equal adjacent transitions: ").append(s.getRisingTransitions()).append('/').append(s.getFallingTransitions()).append('/').append(s.getEqualTransitions()).append('\n')
   .append("Mean absolute adjacent step: ").append(s.getMeanAbsoluteStep()).append('\n').append("Nearest-rank P90/P95: ").append(s.getP90()).append('/').append(s.getP95()).append('\n')
   .append("These are descriptive scalar metrics only; units and movement meaning are unspecified.");
  return b.toString();
 }
}
package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
/** Formats descriptive output without assigning domain-specific meaning to observations. */
public final class MovementPatternReportFormatter {
 public String format(MovementPatternAnalysisResult result){
  if(result==null)return "Movement pattern analysis: no result.";StringBuilder b=new StringBuilder("Movement pattern analysis\n");
  b.append("Validation: ").append(result.getValidation()==null?"unavailable":result.getValidation().isValid()?"valid":"invalid").append('\n');
  if(result.getValidation()!=null)for(String issue:result.getValidation().getIssues())b.append("- ").append(issue).append('\n');
  if(!result.hasProfile())return b.append("Profile unavailable.\n").toString();MovementPatternStatistics s=result.getProfile().getStatistics();
  b.append("Observations: ").append(s.getCount()).append('\n').append("Distinct exact values: ").append(s.getUniqueCount()).append('\n')
   .append("Sum: ").append(s.getSum()).append('\n').append("Mean: ").append(s.getMean()).append('\n').append("Minimum: ").append(s.getMinimum()).append('\n')
   .append("Maximum: ").append(s.getMaximum()).append('\n').append("Median: ").append(s.getMedian()).append('\n')
   .append("Population variance: ").append(s.getPopulationVariance()).append('\n').append("Population standard deviation: ").append(s.getPopulationStandardDeviation()).append('\n')
   .append("Values are caller-supplied scalars; no units, movement semantics, pattern classes or detection verdicts are defined.");return b.toString();
 }
}
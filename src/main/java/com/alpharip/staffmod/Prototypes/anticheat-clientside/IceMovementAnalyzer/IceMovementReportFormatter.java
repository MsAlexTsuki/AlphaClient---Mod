package com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer;
/** Formats observation statistics without claiming ground contact or cheat detection. */
public final class IceMovementReportFormatter {
 public String format(IceMovementAnalysisResult result){
  if(result==null)return "Ice-movement review: no result supplied.";
  IceMovementValidation v=result.getValidation();
  StringBuilder out=new StringBuilder("Ice-movement observation review\n");
  if(v==null||!v.isValid()){
   out.append("Status: INVALID\n");
   if(v!=null)for(String issue:v.getIssues())out.append("- ").append(issue).append('\n');
   return out.toString();
  }
  IceMovementStatistics s=result.getStatistics();
  out.append("Status: VALID REVIEW DATA\n");
  out.append("Count: ").append(s.getCount()).append('\n');
  out.append("Negative: ").append(s.getNegativeCount()).append('\n');
  out.append("Zero: ").append(s.getZeroCount()).append('\n');
  out.append("Positive: ").append(s.getPositiveCount()).append('\n');
  out.append("Mean: ").append(s.getMean()).append('\n');
  out.append("Minimum: ").append(s.getMinimum()==null?"unavailable":s.getMinimum()).append('\n');
  out.append("Maximum: ").append(s.getMaximum()==null?"unavailable":s.getMaximum()).append('\n');
  out.append("Median: ").append(s.getMedian()==null?"unavailable":s.getMedian()).append('\n');
  out.append("Note: the source supplies unlabelled finite numbers. These statistics do not identify units, ice contact, movement physics, or cheating.");
  return out.toString();
 }
}
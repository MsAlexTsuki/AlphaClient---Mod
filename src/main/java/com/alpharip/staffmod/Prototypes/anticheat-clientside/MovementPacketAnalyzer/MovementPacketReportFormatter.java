package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
/** Human-readable report with explicit measurement and detection limitations. */
public final class MovementPacketReportFormatter {
 public String format(MovementPacketAnalysisResult r){
  if(r==null)return "Movement packet analysis: no result.";
  StringBuilder b=new StringBuilder("Movement packet analysis\n");
  b.append("Validation: ").append(r.getValidation()==null?"unavailable":r.getValidation().isValid()?"valid":"invalid").append('\n');
  if(r.getValidation()!=null)for(String issue:r.getValidation().getIssues())b.append("- ").append(issue).append('\n');
  if(!r.hasStatistics())return b.append("Statistics unavailable.\n").toString();
  MovementPacketStatistics s=r.getStatistics();
  b.append("Samples: ").append(s.getSampleCount()).append('\n').append("Valid transitions: ").append(s.getTransitionCount()).append('\n')
   .append("Invalid time intervals: ").append(s.getInvalidIntervalCount()).append('\n').append("Non-finite transitions: ").append(s.getNonFiniteTransitionCount()).append('\n')
   .append("Total displacement: ").append(s.getTotalDistance()).append('\n').append("Mean transition distance: ").append(s.getMeanDistance()).append('\n')
   .append("Maximum transition distance: ").append(s.getMaximumDistance()).append('\n").append("Mean horizontal displacement: ").append(s.getMeanHorizontalDistance()).append('\n')
   .append("Mean speed per second: ").append(s.getMeanSpeedPerSecond()).append('\n').append("Maximum speed per second: ").append(s.getMaximumSpeedPerSecond()).append('\n')
   .append("Metrics describe supplied coordinates only; they are not a cheat verdict. Units, coordinate scale, capture timing and legitimate movement limits are unspecified.");
  return b.toString();
 }
}
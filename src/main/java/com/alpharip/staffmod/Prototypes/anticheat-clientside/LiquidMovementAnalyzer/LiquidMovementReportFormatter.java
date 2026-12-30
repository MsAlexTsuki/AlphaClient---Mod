package com.alpharip.staffmod.staffops.ideas;
public final class LiquidMovementReportFormatter {
 public String format(LiquidMovementAnalysisResult result){
  if(result==null)return "Liquid movement analysis: no result.";
  StringBuilder b=new StringBuilder("Liquid movement analysis\n");
  if(!result.isValid()){b.append("Validation failed:\n");for(String issue:result.getValidation().getIssues())b.append("- ").append(issue).append('\n');return b.toString();}
  LiquidMovementStatistics s=result.getStatistics();b.append("Samples: ").append(s.getCount()).append('\n').append("Negative / zero / positive: ").append(s.getNegativeCount()).append(" / ").append(s.getZeroCount()).append(" / ").append(s.getPositiveCount()).append('\n').append("Minimum / maximum: ").append(s.getMinimum()).append(" / ").append(s.getMaximum()).append('\n').append("Mean / median: ").append(s.getMean()).append(" / ").append(s.getMedian()).append('\n').append("Population standard deviation: ").append(s.getStandardDeviation()).append('\n').append("Adjacent rising / falling / equal: ").append(s.getRisingCount()).append(" / ").append(s.getFallingCount()).append(" / ").append(s.getEqualCount()).append('\n').append("Average absolute adjacent change: ").append(s.getAverageAbsoluteChange()).append('\n').append("Values are caller-supplied scalars; no units, liquid state, movement model, or cheat verdict is inferred.");return b.toString();
 }
}
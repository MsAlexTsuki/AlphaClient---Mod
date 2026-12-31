package com.alpharip.staffmod.staffops.ideas;

/** Formats descriptive jump metrics and their interpretation boundaries. */
public final class JumpReportFormatter {
 public String format(JumpAnalysisResult result){
  StringBuilder out=new StringBuilder("Jump analysis report\n");if(result==null)return out.append("Result is missing.\n").toString();
  JumpValidation v=result.getValidation();if(v==null)return out.append("Validation is missing.\n").toString();out.append("Valid: ").append(v.isValid()).append('\n');for(String m:v.getMessages())out.append("- ").append(m).append('\n');
  JumpStatistics s=result.getStatistics();if(s==null)return out.append("Statistics unavailable.\n").toString();
  out.append("Jump records: ").append(s.getCount()).append('\n').append("Reversed timestamp pairs: ").append(s.getReversedTimestampCount()).append('\n').append("Zero/positive durations: ").append(s.getZeroDurationCount()).append('/').append(s.getPositiveDurationCount()).append('\n');
  if(s.hasDurations())out.append("Duration ms min/max/average: ").append(s.getMinimumDuration()).append('/').append(s.getMaximumDuration()).append('/').append(s.getAverageDuration()).append('\n');
  out.append("Finite/non-finite heights: ").append(s.getFiniteHeightCount()).append('/').append(s.getNonFiniteHeightCount()).append('\n').append("Negative finite heights: ").append(s.getNegativeHeightCount()).append('\n');
  if(s.hasFiniteHeights())out.append("Height min/max/average: ").append(s.getMinimumHeight()).append('/').append(s.getMaximumHeight()).append('/').append(s.getAverageHeight()).append('\n');
  return out.append("Height units and expected ranges are not defined by the source. These metrics are descriptive and are not cheat verdicts.\n").toString();
 }
}

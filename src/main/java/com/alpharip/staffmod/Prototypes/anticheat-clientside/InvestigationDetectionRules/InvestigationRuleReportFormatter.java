package com.alpharip.staffmod.staffops.ideas;

/** Formats validation and descriptive statistics, never a cheat verdict. */
public final class InvestigationRuleReportFormatter {
 public String format(InvestigationRuleAnalysisResult result){
  StringBuilder out=new StringBuilder("Investigation rule definition review\n");if(result==null)return out.append("Result is missing.\n").toString();
  InvestigationRuleValidation v=result.getValidation();if(v==null)return out.append("Validation is missing.\n").toString();
  out.append("Valid: ").append(v.isValid()).append('\n');for(String m:v.getMessages())out.append("- ").append(m).append('\n');
  InvestigationRuleStatistics s=result.getStatistics();if(s==null)return out.append("Statistics unavailable.\nNo rule execution or cheat verdict is performed.\n").toString();
  out.append("Total rules: ").append(s.getTotal()).append('\n').append("Blank names/signals/responses: ").append(s.getBlankNames()).append('/').append(s.getBlankSignals()).append('/').append(s.getBlankResponses()).append('\n')
   .append("Repeated exact rule definitions: ").append(s.getExactDuplicates()).append('\n').append("Name frequencies: ").append(s.getNameCounts()).append('\n').append("Signal frequencies: ").append(s.getSignalCounts()).append('\n').append("Response frequencies: ").append(s.getResponseCounts()).append('\n')
   .append("These are stored labels, not executed conditions or detection results.\n");return out.toString();
 }
}

package com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection;
/** Formats diagnostics; it does not produce cheat verdicts. */
public final class ContextReportFormatter {
 public String format(ContextEvaluation e){
  if(e==null)return "Context evaluation: unavailable";StringBuilder b=new StringBuilder("Context evaluation\nValid input: ").append(e.isValid()).append('\n');
  if(!e.isValid()&&e.getValidation()!=null)for(String issue:e.getValidation().getIssues())b.append("- Validation: ").append(issue).append('\n');
  for(ContextRuleResult r:e.getResults())b.append("- ").append(r.getRuleId()).append(": ").append(r.isMatched()?"MATCHED":"NOT MATCHED").append(" (").append(r.getDiagnostic()).append(")\n");
  return b.append("Matched: ").append(e.getMatchedCount()).append(", unmatched: ").append(e.getUnmatchedCount()).append('\n').append("Rule matches describe supplied context only; they are not cheat verdicts.").toString();
 }
}

package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;import java.util.List;
/** Validates timestamp sessions without collecting input or querying game state. */
public final class ClickConsistencyValidator {
 public ClickConsistencyValidationResult validate(ClickConsistencySession s,ClickConsistencySettings cfg){
  List<ClickConsistencyValidationIssue> out=new ArrayList<ClickConsistencyValidationIssue>();
  if(s==null){out.add(new ClickConsistencyValidationIssue("session",-1,"Session is required."));return new ClickConsistencyValidationResult(out);}
  if(cfg==null)out.add(new ClickConsistencyValidationIssue("settings",-1,"Settings are required."));
  if(s.getId().length()==0)out.add(new ClickConsistencyValidationIssue("id",-1,"Session ID must not be empty."));
  if(cfg!=null&&s.getTimestamps().size()>cfg.getMaximumSamples())out.add(new ClickConsistencyValidationIssue("timestamps",-1,"Session exceeds the configured sample limit."));
  long previous=-1L;List<Long> values=s.getTimestamps();
  for(int i=0;i<values.size();i++){Long v=values.get(i);if(v==null||v.longValue()<0L)out.add(new ClickConsistencyValidationIssue("timestamps",i,"Timestamp must be non-null and non-negative."));else if(i>0&&v.longValue()<previous)out.add(new ClickConsistencyValidationIssue("timestamps",i,"Timestamps must be in non-decreasing order."));else previous=v.longValue();}
  if(s.getCapturedAtMillis()<0L)out.add(new ClickConsistencyValidationIssue("capturedAtMillis",-1,"Capture timestamp must be non-negative."));
  return new ClickConsistencyValidationResult(out);
 }
}

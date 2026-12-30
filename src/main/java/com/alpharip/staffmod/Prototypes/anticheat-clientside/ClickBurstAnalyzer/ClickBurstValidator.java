package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.List;
/** Validates timestamp order and configured limits without querying Minecraft. */
public final class ClickBurstValidator {
 public ClickBurstValidationResult validate(ClickBurstSession s,ClickBurstSettings cfg){
  List<ClickBurstValidationIssue> out=new ArrayList<ClickBurstValidationIssue>();
  if(s==null){out.add(new ClickBurstValidationIssue("session",-1,"Session is required."));return new ClickBurstValidationResult(out);}
  if(cfg==null)out.add(new ClickBurstValidationIssue("settings",-1,"Settings are required."));
  if(s.getId().length()==0)out.add(new ClickBurstValidationIssue("id",-1,"Session ID must not be empty."));
  if(cfg!=null&&s.getTimestamps().size()>cfg.getMaximumSessionSamples())out.add(new ClickBurstValidationIssue("timestamps",-1,"Session exceeds the configured sample limit."));
  long prev=-1L; List<Long> times=s.getTimestamps();
  for(int i=0;i<times.size();i++){Long v=times.get(i);if(v==null||v.longValue()<0L)out.add(new ClickBurstValidationIssue("timestamps",i,"Timestamp must be non-null and non-negative."));else if(i>0&&v.longValue()<prev)out.add(new ClickBurstValidationIssue("timestamps",i,"Timestamps must be in non-decreasing order."));else prev=v.longValue();}
  if(s.getCapturedAtMillis()<0L)out.add(new ClickBurstValidationIssue("capturedAtMillis",-1,"Capture timestamp must be non-negative."));
  return new ClickBurstValidationResult(out);
 }
}

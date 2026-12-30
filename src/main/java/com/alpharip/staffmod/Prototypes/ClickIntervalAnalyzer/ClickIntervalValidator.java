package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList; import java.util.List;
public final class ClickIntervalValidator {
 public ClickIntervalValidationResult validate(ClickIntervalSession session,ClickIntervalSettings settings){
  List<ClickIntervalValidationIssue> issues=new ArrayList<ClickIntervalValidationIssue>();
  if(session==null){issues.add(new ClickIntervalValidationIssue("session",-1,"Session is required."));return new ClickIntervalValidationResult(issues);}
  if(session.getId()==null||session.getId().trim().isEmpty())issues.add(new ClickIntervalValidationIssue("id",-1,"Session ID must not be blank."));
  List<Long> values=session.getTimestamps();
  if(values==null)issues.add(new ClickIntervalValidationIssue("timestamps",-1,"Timestamp list is required."));
  else{
   if(values.size()<2)issues.add(new ClickIntervalValidationIssue("timestamps",-1,"At least two timestamps are required."));
   if(settings!=null&&values.size()>settings.getMaximumTimestamps())issues.add(new ClickIntervalValidationIssue("timestamps",-1,"Timestamp count exceeds the configured maximum."));
   long previous=-1L;
   for(int i=0;i<values.size();i++){Long current=values.get(i);if(current==null||current.longValue()<0L)issues.add(new ClickIntervalValidationIssue("timestamps",i,"Timestamp must be non-null and non-negative."));else{if(i>0&&current.longValue()<previous)issues.add(new ClickIntervalValidationIssue("timestamps",i,"Timestamps must be ordered from oldest to newest."));previous=current.longValue();}}
  }
  if(session.getCapturedAtMillis()<0L)issues.add(new ClickIntervalValidationIssue("capturedAtMillis",-1,"Capture timestamp must be non-negative."));
  return new ClickIntervalValidationResult(issues);
 }
}
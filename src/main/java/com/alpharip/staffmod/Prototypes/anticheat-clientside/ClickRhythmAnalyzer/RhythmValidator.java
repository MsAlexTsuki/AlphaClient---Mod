package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Validates session identity, bounded timestamp input and strict timestamp ordering. */
public final class RhythmValidator {
 public RhythmValidationResult validate(RhythmSession session,RhythmSettings settings){
 List<RhythmValidationIssue> out=new ArrayList<RhythmValidationIssue>();if(settings==null)out.add(new RhythmValidationIssue("settings",-1,"Settings are required."));
 if(session==null){out.add(new RhythmValidationIssue("session",-1,"Session is required."));return new RhythmValidationResult(out);}
 if(session.getId()==null||session.getId().trim().isEmpty())out.add(new RhythmValidationIssue("id",-1,"Session ID must not be blank."));
 if(session.getCapturedAtMillis()<0)out.add(new RhythmValidationIssue("capturedAtMillis",-1,"Capture timestamp must be non-negative."));
 List<Long> ts=session.getTimestamps();if(ts==null){out.add(new RhythmValidationIssue("timestamps",-1,"Timestamp list is required."));return new RhythmValidationResult(out);}
 if(ts.size()<3)out.add(new RhythmValidationIssue("timestamps",-1,"At least three timestamps are required to compare two intervals."));
 if(settings!=null&&ts.size()>settings.getMaximumTimestamps())out.add(new RhythmValidationIssue("timestamps",-1,"Timestamp count exceeds configured maximum."));
 long previous=-1;for(int i=0;i<ts.size();i++){Long v=ts.get(i);if(v==null)out.add(new RhythmValidationIssue("timestamps",i,"Timestamp must not be null."));
 else if(v.longValue()<0)out.add(new RhythmValidationIssue("timestamps",i,"Timestamp must be non-negative."));
 else{if(i>0&&v.longValue()<=previous)out.add(new RhythmValidationIssue("timestamps",i,"Timestamps must be strictly increasing."));previous=v.longValue();}}
 return new RhythmValidationResult(out);}
}

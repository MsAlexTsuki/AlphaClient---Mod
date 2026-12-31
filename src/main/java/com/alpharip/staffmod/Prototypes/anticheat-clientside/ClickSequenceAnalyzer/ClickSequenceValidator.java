package com.alpharip.staffmod.prototypes.anticheat.clicksequence; import java.util.*;
public final class ClickSequenceValidator {public List<String> validate(ClickSequenceInput in,ClickSequenceSettings s){List<String> e=new ArrayList<String>();
 if(in==null){e.add("Input is required.");return e;}if(s==null){e.add("Settings are required.");return e;}
 if(in.getId().isEmpty())e.add("Sequence ID is empty.");List<Long> t=in.getTimestamps();if(t.size()>s.maximumClicks)e.add("Maximum click count exceeded.");
 Long prev=null;for(Long v:t){if(v==null||v<0){e.add("Timestamp must be non-negative.");continue;}if(prev!=null&&v<prev)e.add("Timestamps are not ordered.");prev=v;}return e;}}
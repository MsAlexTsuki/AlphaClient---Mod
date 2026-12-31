package com.alpharip.staffmod.clickburstanalyzer;

/** One validation problem and its sample index (-1 for session fields). */
public final class ClickBurstValidationIssue {
 private final String field,message; private final int sampleIndex;
 public ClickBurstValidationIssue(String field,int index,String message){this.field=field==null?"":field;sampleIndex=index;this.message=message==null?"":message;}
 public String getField(){return field;} public int getSampleIndex(){return sampleIndex;} public String getMessage(){return message;}
}

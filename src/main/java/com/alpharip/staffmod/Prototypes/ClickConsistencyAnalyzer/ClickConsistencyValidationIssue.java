package com.alpharip.staffmod.clickconsistencianalyzer;

/** One invalid session field or timestamp index. */
public final class ClickConsistencyValidationIssue {
 private final String field,message;private final int sampleIndex;
 public ClickConsistencyValidationIssue(String field,int index,String message){this.field=field==null?"":field;sampleIndex=index;this.message=message==null?"":message;}
 public String getField(){return field;}public int getSampleIndex(){return sampleIndex;}public String getMessage(){return message;}
}

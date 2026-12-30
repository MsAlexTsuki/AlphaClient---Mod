package com.alpharip.staffmod.clickintervalanalyzer;
/** One validation failure and its optional source timestamp index. */
public final class ClickIntervalValidationIssue {
 private final String field,message; private final int index;
 public ClickIntervalValidationIssue(String field,int index,String message){this.field=field;this.index=index;this.message=message;}
 public String getField(){return field;} public int getIndex(){return index;} public String getMessage(){return message;}
}
package com.alpharip.staffmod.clickrhythmanalyzer;
/** One validation finding with a field name and optional timestamp index. */
public final class RhythmValidationIssue {
 private final String field,message;private final int index;
 public RhythmValidationIssue(String field,int index,String message){this.field=field;this.index=index;this.message=message;}
 public String getField(){return field;} public int getIndex(){return index;} public String getMessage(){return message;}
 public String toString(){return field+(index>=0?"["+index+"]":"")+": "+message;}
}

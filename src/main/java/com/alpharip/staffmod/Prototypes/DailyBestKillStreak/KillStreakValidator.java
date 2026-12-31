package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.time.LocalDate;import java.util.ArrayList;import java.util.List;
public final class KillStreakValidator {
 private KillStreakValidator(){}
 public static String requireText(String value,String field){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException(field+" is required");return value.trim();}
 public static KillStreakValidationResult validate(String id,LocalDate date,long timestamp){
  List<KillStreakValidationIssue> out=new ArrayList<KillStreakValidationIssue>();
  if(id==null||id.trim().isEmpty())out.add(new KillStreakValidationIssue("subjectId","Subject identifier is required."));
  if(date==null)out.add(new KillStreakValidationIssue("date","Calendar date is required."));
  if(timestamp<0)out.add(new KillStreakValidationIssue("timestamp","Timestamp cannot be negative."));
  return new KillStreakValidationResult(out);
 }
}

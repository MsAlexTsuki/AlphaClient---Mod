package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
public final class TeamRosterValidator {
 private TeamRosterValidator(){}
 public static String required(String value,String field){
  if(value==null||value.trim().isEmpty())throw new IllegalArgumentException(field+" is required");
  return value.trim();
 }
}

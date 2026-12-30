package com.alpharip.staffmod.prototypes.dailybestkillstreak;
/** One field-specific validation finding. */
public final class KillStreakValidationIssue {
 private final String field,message;
 public KillStreakValidationIssue(String field,String message){this.field=field;this.message=message;}
 public String getField(){return field;}public String getMessage(){return message;}
}

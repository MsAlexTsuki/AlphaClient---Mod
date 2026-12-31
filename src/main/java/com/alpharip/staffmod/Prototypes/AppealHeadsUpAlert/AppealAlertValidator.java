package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
public final class AppealAlertValidator {
 private AppealAlertValidator(){}
 public static String required(String value,String field){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException(field+" is required");return value.trim();}
 public static void validate(AppealAlert alert,AppealAlertSettings settings){if(alert==null)throw new IllegalArgumentException("alert is required");if(alert.getSummary().length()>settings.getMaxSummaryLength())throw new IllegalArgumentException("summary exceeds configured limit");}
}

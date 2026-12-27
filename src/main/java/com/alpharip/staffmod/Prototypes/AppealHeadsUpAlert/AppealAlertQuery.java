package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
public final class AppealAlertQuery {
 private final String caseId,text;private final AppealAlertStatus status;private final AppealAlertPriority priority;
 public AppealAlertQuery(String caseId,String text,AppealAlertStatus status,AppealAlertPriority priority){this.caseId=clean(caseId);this.text=clean(text).toLowerCase(java.util.Locale.ROOT);this.status=status;this.priority=priority;}
 public static AppealAlertQuery all(){return new AppealAlertQuery("","",null,null);}private static String clean(String s){return s==null?"":s.trim();}
 public String getCaseId(){return caseId;}public String getText(){return text;}public AppealAlertStatus getStatus(){return status;}public AppealAlertPriority getPriority(){return priority;}
}

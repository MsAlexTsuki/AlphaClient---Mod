package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
public final class AppealAlertEvent {
 private final AppealAlertEventType type;private final String alertId,caseId,actorId;private final long timestamp;
 public AppealAlertEvent(AppealAlertEventType type,String alertId,String caseId,String actorId,long timestamp){if(type==null)throw new IllegalArgumentException("type required");this.type=type;this.alertId=alertId==null?"":alertId;this.caseId=caseId==null?"":caseId;this.actorId=actorId==null?"":actorId;this.timestamp=timestamp;}
 public AppealAlertEventType getType(){return type;}public String getAlertId(){return alertId;}public String getCaseId(){return caseId;}public String getActorId(){return actorId;}public long getTimestamp(){return timestamp;}
}

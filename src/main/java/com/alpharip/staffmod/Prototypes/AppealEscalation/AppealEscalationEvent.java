package com.alpharip.staffmod.Prototypes.AppealEscalation;
/** Immutable audit event for an escalation lifecycle change. */
public final class AppealEscalationEvent {
 private final String id,escalationId,actorId,details; private final AppealEscalationEventType type; private final long timestamp;
 public AppealEscalationEvent(String id,String escalationId,String actorId,AppealEscalationEventType type,String details,long timestamp){
  this.id=req(id);this.escalationId=req(escalationId);this.actorId=req(actorId);if(type==null||timestamp<=0)throw new IllegalArgumentException("Event type and timestamp required");
  this.type=type;this.details=details==null?"":details.trim();this.timestamp=timestamp;
 }
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("Required event field missing");return s.trim();}
 public String getId(){return id;}public String getEscalationId(){return escalationId;}public String getActorId(){return actorId;}
 public AppealEscalationEventType getType(){return type;}public String getDetails(){return details;}public long getTimestamp(){return timestamp;}
}

package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
public final class EvidenceEvent {
 private final String id,evidenceId,actorId,details;private final EvidenceEventType type;private final long timestamp;
 public EvidenceEvent(String id,String evidenceId,String actorId,EvidenceEventType type,String details,long timestamp){
  this.id=req(id);this.evidenceId=req(evidenceId);this.actorId=req(actorId);if(type==null||timestamp<=0)throw new IllegalArgumentException("Type and timestamp required");
  this.type=type;this.details=details==null?"":details.trim();this.timestamp=timestamp;
 }
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("Required event field missing");return s.trim();}
 public String getId(){return id;}public String getEvidenceId(){return evidenceId;}public String getActorId(){return actorId;}
 public EvidenceEventType getType(){return type;}public String getDetails(){return details;}public long getTimestamp(){return timestamp;}
}

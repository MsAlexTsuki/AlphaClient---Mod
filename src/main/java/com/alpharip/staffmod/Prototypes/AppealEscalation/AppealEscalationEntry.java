package com.alpharip.staffmod.Prototypes.AppealEscalation;
/** Immutable current snapshot of one escalation. */
public final class AppealEscalationEntry {
 private final String id,appealId,reason,createdBy,assignedReviewer,resolution;
 private final long createdAt,updatedAt,closedAt;
 private final AppealEscalationPriority priority; private final AppealEscalationStatus status;
 public AppealEscalationEntry(String id,String appealId,String reason,String createdBy,String assignedReviewer,
   String resolution,long createdAt,long updatedAt,long closedAt,AppealEscalationPriority priority,AppealEscalationStatus status){
  this.id=req(id,"id");this.appealId=req(appealId,"appealId");this.reason=req(reason,"reason");this.createdBy=req(createdBy,"createdBy");
  this.assignedReviewer=clean(assignedReviewer);this.resolution=clean(resolution);
  if(createdAt<=0||updatedAt<createdAt||closedAt<0)throw new IllegalArgumentException("Invalid escalation timestamps");
  this.createdAt=createdAt;this.updatedAt=updatedAt;this.closedAt=closedAt;
  if(priority==null||status==null)throw new IllegalArgumentException("Priority and status required");
  this.priority=priority;this.status=status;
 }
 private static String req(String s,String n){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException(n+" required");return s.trim();}
 private static String clean(String s){return s==null?"":s.trim();}
 public String getId(){return id;} public String getAppealId(){return appealId;} public String getReason(){return reason;}
 public String getCreatedBy(){return createdBy;} public String getAssignedReviewer(){return assignedReviewer;} public String getResolution(){return resolution;}
 public long getCreatedAt(){return createdAt;} public long getUpdatedAt(){return updatedAt;} public long getClosedAt(){return closedAt;}
 public AppealEscalationPriority getPriority(){return priority;} public AppealEscalationStatus getStatus(){return status;}
 public AppealEscalationEntry revise(String reviewer,String resolution,long updated,long closed,AppealEscalationPriority p,AppealEscalationStatus s){
  return new AppealEscalationEntry(id,appealId,reason,createdBy,reviewer,resolution,createdAt,updated,closed,p,s);
 }
}

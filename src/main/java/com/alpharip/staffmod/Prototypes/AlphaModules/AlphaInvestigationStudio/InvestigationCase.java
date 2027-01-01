package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

/** Immutable investigation dossier. */
public final class InvestigationCase {
 private final String id,title,description,createdBy,assignee; private final long createdAt,updatedAt; private final InvestigationStatus status; private final InvestigationPriority priority;
 public InvestigationCase(String id,String title,String description,String createdBy,String assignee,long createdAt,long updatedAt,InvestigationStatus status,InvestigationPriority priority){
  this.id=required(id,"id");this.title=required(title,"title");this.description=safe(description);this.createdBy=safe(createdBy);this.assignee=safe(assignee);this.createdAt=createdAt;this.updatedAt=updatedAt;this.status=status==null?InvestigationStatus.OPEN:status;this.priority=priority==null?InvestigationPriority.NORMAL:priority;
 }
 private static String required(String s,String n){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException(n+" is required");return s.trim();}
 private static String safe(String s){return s==null?"":s.trim();}
 public String getId(){return id;}public String getTitle(){return title;}public String getDescription(){return description;}public String getCreatedBy(){return createdBy;}public String getAssignee(){return assignee;}public long getCreatedAt(){return createdAt;}public long getUpdatedAt(){return updatedAt;}public InvestigationStatus getStatus(){return status;}public InvestigationPriority getPriority(){return priority;}
 public InvestigationCase update(String title,String description,String assignee,InvestigationStatus status,InvestigationPriority priority,long now){return new InvestigationCase(id,title,description,createdBy,assignee,createdAt,now,status,priority);}
}

package com.alpharip.staffmod.alphacheatinvestigationsuite;

public final class InvestigationCase {
 private final String id,reference,title,description,createdBy,assignee; private final InvestigationCaseStatus status; private final long createdAt,updatedAt;
 public InvestigationCase(String id,String reference,String title,String description,String createdBy,String assignee,InvestigationCaseStatus status,long createdAt,long updatedAt){this.id=id;this.reference=reference;this.title=title;this.description=description;this.createdBy=createdBy;this.assignee=assignee;this.status=status;this.createdAt=createdAt;this.updatedAt=updatedAt;}
 public String getId(){return id;} public String getReference(){return reference;} public String getTitle(){return title;} public String getDescription(){return description;} public String getCreatedBy(){return createdBy;} public String getAssignee(){return assignee;} public InvestigationCaseStatus getStatus(){return status;} public long getCreatedAt(){return createdAt;} public long getUpdatedAt(){return updatedAt;}
 public InvestigationCase withStatus(InvestigationCaseStatus s,long now){return new InvestigationCase(id,reference,title,description,createdBy,assignee,s,createdAt,now);} public InvestigationCase withAssignee(String a,long now){return new InvestigationCase(id,reference,title,description,createdBy,a,status,createdAt,now);}
}

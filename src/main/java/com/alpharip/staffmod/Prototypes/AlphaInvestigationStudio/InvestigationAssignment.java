package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

public final class InvestigationAssignment {
 private final String investigationId,assignee,assignedBy;private final long assignedAt;
 public InvestigationAssignment(String id,String assignee,String assignedBy,long at){investigationId=InvestigationValidator.required(id,"investigationId");this.assignee=InvestigationValidator.required(assignee,"assignee");this.assignedBy=InvestigationValidator.optional(assignedBy);InvestigationValidator.timestamp(at);assignedAt=at;}
 public String getInvestigationId(){return investigationId;}public String getAssignee(){return assignee;}public String getAssignedBy(){return assignedBy;}public long getAssignedAt(){return assignedAt;}
}

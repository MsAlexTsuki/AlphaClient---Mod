package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

public final class InvestigationNotification {
 private final String id,investigationId,title,message;private final long createdAt;private boolean read;
 public InvestigationNotification(String id,String caseId,String title,String message,long at){this.id=InvestigationValidator.required(id,"notification id");investigationId=InvestigationValidator.required(caseId,"investigationId");this.title=InvestigationValidator.required(title,"title");this.message=InvestigationValidator.optional(message);InvestigationValidator.timestamp(at);createdAt=at;}
 public String getId(){return id;}public String getInvestigationId(){return investigationId;}public String getTitle(){return title;}public String getMessage(){return message;}public long getCreatedAt(){return createdAt;}public synchronized boolean isRead(){return read;}public synchronized void markRead(){read=true;}
}

package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

public final class InvestigationEvent implements InvestigationEventData {
 private final String id,investigationId,type,summary,actor;private final long timestamp;
 public InvestigationEvent(String id,String caseId,String type,String summary,String actor,long timestamp){this.id=InvestigationValidator.required(id,"event id");investigationId=InvestigationValidator.required(caseId,"investigationId");this.type=InvestigationValidator.required(type,"type");this.summary=InvestigationValidator.optional(summary);this.actor=InvestigationValidator.optional(actor);InvestigationValidator.timestamp(timestamp);this.timestamp=timestamp;}
 public String getId(){return id;}public String getInvestigationId(){return investigationId;}public String getType(){return type;}public String getSummary(){return summary;}public String getActor(){return actor;}public long getTimestampMillis(){return timestamp;}
}

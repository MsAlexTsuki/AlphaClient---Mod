package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

public final class InvestigationChange {
 private final String investigationId,actor,description;private final long timestamp;
 public InvestigationChange(String id,String actor,String description,long timestamp){investigationId=InvestigationValidator.required(id,"investigationId");this.actor=InvestigationValidator.optional(actor);this.description=InvestigationValidator.optional(description);this.timestamp=timestamp;}
 public String getInvestigationId(){return investigationId;}public String getActor(){return actor;}public String getDescription(){return description;}public long getTimestamp(){return timestamp;}
}

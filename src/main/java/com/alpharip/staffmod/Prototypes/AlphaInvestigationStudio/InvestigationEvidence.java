package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

public final class InvestigationEvidence {
 private final String id,investigationId,label,description,reference,addedBy;private final long addedAt;
 public InvestigationEvidence(String id,String caseId,String label,String description,String reference,String addedBy,long addedAt){this.id=InvestigationValidator.required(id,"evidence id");investigationId=InvestigationValidator.required(caseId,"investigationId");this.label=InvestigationValidator.required(label,"label");this.description=InvestigationValidator.optional(description);this.reference=InvestigationValidator.optional(reference);this.addedBy=InvestigationValidator.optional(addedBy);InvestigationValidator.timestamp(addedAt);this.addedAt=addedAt;}
 public String getId(){return id;}public String getInvestigationId(){return investigationId;}public String getLabel(){return label;}public String getDescription(){return description;}public String getReference(){return reference;}public String getAddedBy(){return addedBy;}public long getAddedAt(){return addedAt;}
}

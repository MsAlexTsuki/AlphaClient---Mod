package com.alpharip.staffmod.alphacheatinvestigationsuite;

/** Stores a user-supplied evidence reference only; does not fetch or validate its target. */
public final class InvestigationEvidenceReference {
 private final String id,caseId,reference,description,addedBy; private final long addedAt;
 public InvestigationEvidenceReference(String id,String caseId,String reference,String description,String addedBy,long addedAt){this.id=id;this.caseId=caseId;this.reference=reference;this.description=description;this.addedBy=addedBy;this.addedAt=addedAt;} public String getId(){return id;} public String getCaseId(){return caseId;} public String getReference(){return reference;} public String getDescription(){return description;} public String getAddedBy(){return addedBy;} public long getAddedAt(){return addedAt;}
}

package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
public final class EvidenceRequest {
 private final String appealId,label,reference,description,submittedBy;private final EvidenceType type;
 public EvidenceRequest(String appealId,String label,String reference,String description,String submittedBy,EvidenceType type){
  this.appealId=appealId;this.label=label;this.reference=reference;this.description=description;this.submittedBy=submittedBy;this.type=type;
 }
 public String getAppealId(){return appealId;}public String getLabel(){return label;}public String getReference(){return reference;}
 public String getDescription(){return description;}public String getSubmittedBy(){return submittedBy;}public EvidenceType getType(){return type;}
}

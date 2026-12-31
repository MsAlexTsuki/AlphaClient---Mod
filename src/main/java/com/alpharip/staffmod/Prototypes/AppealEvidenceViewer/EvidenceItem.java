package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
/** Immutable evidence metadata. The reference is opaque; this class never opens or downloads it. */
public final class EvidenceItem {
 private final String id,appealId,label,reference,description,submittedBy,reviewedBy,reviewNote;
 private final EvidenceType type;private final EvidenceStatus status;private final long submittedAt,updatedAt;
 public EvidenceItem(String id,String appealId,String label,String reference,String description,String submittedBy,String reviewedBy,String reviewNote,
  EvidenceType type,EvidenceStatus status,long submittedAt,long updatedAt){
  this.id=req(id);this.appealId=req(appealId);this.label=req(label);this.reference=req(reference);this.description=clean(description);
  this.submittedBy=req(submittedBy);this.reviewedBy=clean(reviewedBy);this.reviewNote=clean(reviewNote);
  if(type==null||status==null||submittedAt<=0||updatedAt<submittedAt)throw new IllegalArgumentException("Invalid evidence metadata");
  this.type=type;this.status=status;this.submittedAt=submittedAt;this.updatedAt=updatedAt;
 }
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("Required evidence field missing");return s.trim();}
 private static String clean(String s){return s==null?"":s.trim();}
 public String getId(){return id;}public String getAppealId(){return appealId;}public String getLabel(){return label;}public String getReference(){return reference;}
 public String getDescription(){return description;}public String getSubmittedBy(){return submittedBy;}public String getReviewedBy(){return reviewedBy;}
 public String getReviewNote(){return reviewNote;}public EvidenceType getType(){return type;}public EvidenceStatus getStatus(){return status;}
 public long getSubmittedAt(){return submittedAt;}public long getUpdatedAt(){return updatedAt;}
 public EvidenceItem revise(EvidenceStatus s,String reviewer,String note,long now){return new EvidenceItem(id,appealId,label,reference,description,submittedBy,reviewer,note,type,s,submittedAt,now);}
}

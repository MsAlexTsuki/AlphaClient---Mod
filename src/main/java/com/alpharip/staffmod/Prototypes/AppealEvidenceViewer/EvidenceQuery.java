package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
public final class EvidenceQuery {
 private final String appealId,submitter,text;private final EvidenceType type;private final EvidenceStatus status;
 public EvidenceQuery(String appealId,String submitter,String text,EvidenceType type,EvidenceStatus status){this.appealId=clean(appealId);this.submitter=clean(submitter);this.text=clean(text);this.type=type;this.status=status;}
 private static String clean(String s){return s==null?"":s.trim().toLowerCase(java.util.Locale.ROOT);}
 public String getAppealId(){return appealId;}public String getSubmitter(){return submitter;}public String getText(){return text;}public EvidenceType getType(){return type;}public EvidenceStatus getStatus(){return status;}
}

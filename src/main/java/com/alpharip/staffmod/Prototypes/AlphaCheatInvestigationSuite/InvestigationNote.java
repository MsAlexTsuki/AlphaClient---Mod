package com.alpharip.staffmod.alphacheatinvestigationsuite;

public final class InvestigationNote {
 private final String id,caseId,author,text; private final long createdAt;
 public InvestigationNote(String id,String caseId,String author,String text,long createdAt){this.id=id;this.caseId=caseId;this.author=author;this.text=text;this.createdAt=createdAt;} public String getId(){return id;} public String getCaseId(){return caseId;} public String getAuthor(){return author;} public String getText(){return text;} public long getCreatedAt(){return createdAt;}
}

package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

public final class InvestigationNote {
 private final String id,investigationId,author,text;private final long createdAt;
 public InvestigationNote(String id,String caseId,String author,String text,long at){this.id=InvestigationValidator.required(id,"note id");investigationId=InvestigationValidator.required(caseId,"investigationId");this.author=InvestigationValidator.optional(author);this.text=InvestigationValidator.required(text,"note text");InvestigationValidator.timestamp(at);createdAt=at;}
 public String getId(){return id;}public String getInvestigationId(){return investigationId;}public String getAuthor(){return author;}public String getText(){return text;}public long getCreatedAt(){return createdAt;}
}

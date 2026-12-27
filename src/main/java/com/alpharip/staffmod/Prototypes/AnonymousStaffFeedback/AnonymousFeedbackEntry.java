package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

import java.time.Instant;
public final class AnonymousFeedbackEntry {
 private final String id, message, staffNote;
 private final FeedbackCategory category;
 private final FeedbackStatus status;
 private final Instant submittedAt, updatedAt;
 public AnonymousFeedbackEntry(String id,String message,FeedbackCategory category,FeedbackStatus status,Instant submittedAt,Instant updatedAt,String staffNote){
  if(id==null||id.trim().isEmpty()||message==null||category==null||status==null||submittedAt==null||updatedAt==null)throw new IllegalArgumentException("Required feedback fields are missing");
  this.id=id;this.message=message;this.category=category;this.status=status;this.submittedAt=submittedAt;this.updatedAt=updatedAt;this.staffNote=staffNote;
 }
 public String getId(){return id;} public String getMessage(){return message;} public FeedbackCategory getCategory(){return category;}
 public FeedbackStatus getStatus(){return status;} public Instant getSubmittedAt(){return submittedAt;} public Instant getUpdatedAt(){return updatedAt;} public String getStaffNote(){return staffNote;}
 public AnonymousFeedbackEntry withStatus(FeedbackStatus next,Instant at,String note){return new AnonymousFeedbackEntry(id,message,category,next,submittedAt,at,note);}
}

package com.alpharip.staffmod.Prototypes.AppealReopen;
/** Immutable lifecycle snapshot; approval does not mutate the source appeal. */ public final class AppealReopenCase {
 private final String id,appealId,requesterId,reason,reviewerId,note;private final long createdAt,updatedAt,decidedAt;private final AppealReopenStatus status;
 public AppealReopenCase(String id,String appeal,String requester,String reason,String reviewer,String note,long created,long updated,long decided,AppealReopenStatus status){
 this.id=req(id);appealId=req(appeal);requesterId=req(requester);this.reason=req(reason);reviewerId=clean(reviewer);this.note=clean(note);
 if(created<=0||updated<created||decided<0||status==null)throw new IllegalArgumentException("Invalid lifecycle data");createdAt=created;updatedAt=updated;decidedAt=decided;this.status=status;}
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("Required value missing");return s.trim();}private static String clean(String s){return s==null?"":s.trim();}
 public String getId(){return id;}public String getAppealId(){return appealId;}public String getRequesterId(){return requesterId;}public String getReason(){return reason;}public String getReviewerId(){return reviewerId;}public String getNote(){return note;}
 public long getCreatedAt(){return createdAt;}public long getUpdatedAt(){return updatedAt;}public long getDecidedAt(){return decidedAt;}public AppealReopenStatus getStatus(){return status;}
 public AppealReopenCase revise(String reviewer,String note,long updated,long decided,AppealReopenStatus next){return new AppealReopenCase(id,appealId,requesterId,reason,reviewer,note,createdAt,updated,decided,next);}}

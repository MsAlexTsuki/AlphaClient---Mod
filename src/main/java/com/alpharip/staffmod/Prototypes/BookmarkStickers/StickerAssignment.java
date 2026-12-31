package com.alpharip.staffmod.prototypes.bookmarkstickers;

public final class StickerAssignment {
 private final String bookmarkId,ownerId,stickerId;
 private final long assignedAt;
 public StickerAssignment(String bookmarkId,String ownerId,String stickerId,long assignedAt){
  this.bookmarkId=req(bookmarkId);this.ownerId=req(ownerId);this.stickerId=req(stickerId);
  if(assignedAt<0)throw new IllegalArgumentException("assignedAt must be non-negative");this.assignedAt=assignedAt;
 }
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("value required");return s.trim();}
 public String getBookmarkId(){return bookmarkId;}public String getOwnerId(){return ownerId;}public String getStickerId(){return stickerId;}public long getAssignedAt(){return assignedAt;}
}
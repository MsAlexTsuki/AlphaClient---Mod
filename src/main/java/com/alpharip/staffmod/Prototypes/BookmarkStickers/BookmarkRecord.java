package com.alpharip.staffmod.prototypes.bookmarkstickers;

public final class BookmarkRecord {
 private final String id,ownerId,label,target;
 private final long createdAt;
 public BookmarkRecord(String id,String ownerId,String label,String target,long createdAt){
  this.id=req(id,"id");this.ownerId=req(ownerId,"ownerId");this.label=req(label,"label");this.target=req(target,"target");
  if(createdAt<0)throw new IllegalArgumentException("createdAt must be non-negative");this.createdAt=createdAt;
 }
 private static String req(String s,String n){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException(n+" required");return s.trim();}
 public String getId(){return id;}public String getOwnerId(){return ownerId;}public String getLabel(){return label;}public String getTarget(){return target;}public long getCreatedAt(){return createdAt;}
}
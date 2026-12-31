package com.alpharip.staffmod.prototypes.bookmarkstickers;

public final class StickerOwnership {
 private final String ownerId,stickerId,source;
 private final long acquiredAt;
 public StickerOwnership(String ownerId,String stickerId,String source,long acquiredAt){
  this.ownerId=req(ownerId);this.stickerId=req(stickerId);this.source=source==null?"unspecified":source.trim();
  if(acquiredAt<0)throw new IllegalArgumentException("acquiredAt must be non-negative");this.acquiredAt=acquiredAt;
 }
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("value required");return s.trim();}
 public String getOwnerId(){return ownerId;}public String getStickerId(){return stickerId;}public String getSource(){return source;}public long getAcquiredAt(){return acquiredAt;}
}
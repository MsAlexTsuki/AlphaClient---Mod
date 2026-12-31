package com.alpharip.staffmod.prototypes.bookmarkstickers;

public final class StickerHistoryEntry {
 private final String action,bookmarkId,ownerId,stickerId;private final long timestamp;
 public StickerHistoryEntry(String action,String bookmarkId,String ownerId,String stickerId,long timestamp){
  this.action=req(action);this.bookmarkId=req(bookmarkId);this.ownerId=req(ownerId);this.stickerId=req(stickerId);
  if(timestamp<0)throw new IllegalArgumentException("timestamp must be non-negative");this.timestamp=timestamp;
 }
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("value required");return s.trim();}
 public String getAction(){return action;}public String getBookmarkId(){return bookmarkId;}public String getOwnerId(){return ownerId;}public String getStickerId(){return stickerId;}public long getTimestamp(){return timestamp;}
}
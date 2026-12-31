package com.alpharip.staffmod.prototypes.bookmarkstickers;
public final class StickerViewModel {
 private final String bookmarkId,stickerId,stickerName,rarity;private final boolean assigned;
 public StickerViewModel(String bookmarkId,String stickerId,String stickerName,String rarity,boolean assigned){
  this.bookmarkId=bookmarkId;this.stickerId=stickerId;this.stickerName=stickerName;this.rarity=rarity;this.assigned=assigned;
 }
 public String getBookmarkId(){return bookmarkId;}public String getStickerId(){return stickerId;}public String getStickerName(){return stickerName;}public String getRarity(){return rarity;}public boolean isAssigned(){return assigned;}
}
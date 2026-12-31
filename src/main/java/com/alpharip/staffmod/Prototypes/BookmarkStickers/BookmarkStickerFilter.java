package com.alpharip.staffmod.prototypes.bookmarkstickers;
public final class BookmarkStickerFilter {
 private final String ownerId,stickerId,text;
 public BookmarkStickerFilter(String owner,String sticker,String text){ownerId=clean(owner);stickerId=clean(sticker);this.text=clean(text);}
 private static String clean(String s){return s==null||s.trim().isEmpty()?null:s.trim();}
 public String getOwnerId(){return ownerId;}public String getStickerId(){return stickerId;}public String getText(){return text;}
}
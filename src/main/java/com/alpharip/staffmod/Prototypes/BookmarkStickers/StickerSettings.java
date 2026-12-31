package com.alpharip.staffmod.prototypes.bookmarkstickers;
public final class StickerSettings {
 private final boolean requireOwnership,allowReplacement,recordHistory;private final int historyLimit;
 public StickerSettings(boolean requireOwnership,boolean allowReplacement,boolean recordHistory,int historyLimit){
  if(historyLimit<1)throw new IllegalArgumentException("historyLimit must be positive");
  this.requireOwnership=requireOwnership;this.allowReplacement=allowReplacement;this.recordHistory=recordHistory;this.historyLimit=historyLimit;
 }
 public static StickerSettings defaults(){return new StickerSettings(true,false,true,500);}
 public boolean isRequireOwnership(){return requireOwnership;}public boolean isAllowReplacement(){return allowReplacement;}
 public boolean isRecordHistory(){return recordHistory;}public int getHistoryLimit(){return historyLimit;}
}
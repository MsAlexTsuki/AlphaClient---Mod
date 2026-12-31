package com.alpharip.staffmod.prototypes.bountyboard;
/** Local board, history, source-length, and replacement settings. */
public final class BountyBoardSettings {
 private final boolean enabled,history,replace;private final int historyLimit,sourceLimit;
 public BountyBoardSettings(boolean e,boolean h,int hl,int sl,boolean r){if(hl<1||sl<32)throw new IllegalArgumentException("Invalid limits.");enabled=e;history=h;historyLimit=hl;sourceLimit=sl;replace=r;}
 public static BountyBoardSettings defaults(){return new BountyBoardSettings(true,true,500,512,true);}
 public boolean isEnabled(){return enabled;}public boolean recordsHistory(){return history;}public int getHistoryLimit(){return historyLimit;}public int getSourceLimit(){return sourceLimit;}public boolean replacesExisting(){return replace;}
}
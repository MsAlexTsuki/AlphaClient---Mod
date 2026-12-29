package com.alpharip.staffmod.Prototypes.AppealReversalRate;

public final class AppealReversalSettings {
 private final boolean enabled;private final int maxRecords,maxHistory;
 public AppealReversalSettings(boolean e,int r,int h){enabled=e;maxRecords=Math.max(1,r);maxHistory=Math.max(1,h);}
 public static AppealReversalSettings defaults(){return new AppealReversalSettings(true,5000,250);}
 public boolean isEnabled(){return enabled;}public int getMaxRecords(){return maxRecords;}public int getMaxHistory(){return maxHistory;}
}
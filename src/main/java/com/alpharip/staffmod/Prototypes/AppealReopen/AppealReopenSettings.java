package com.alpharip.staffmod.Prototypes.AppealReopen;
public final class AppealReopenSettings {private final boolean enabled;private final int reasonLimit,noteLimit,requestLimit,historyLimit;
 public AppealReopenSettings(boolean e,int r,int n,int q,int h){if(r<1||n<1||q<1||h<1)throw new IllegalArgumentException("Limits must be positive");enabled=e;reasonLimit=r;noteLimit=n;requestLimit=q;historyLimit=h;}
 public static AppealReopenSettings defaults(){return new AppealReopenSettings(true,1000,1000,500,2000);}public boolean isEnabled(){return enabled;}public int getReasonLimit(){return reasonLimit;}public int getNoteLimit(){return noteLimit;}public int getRequestLimit(){return requestLimit;}public int getHistoryLimit(){return historyLimit;}}

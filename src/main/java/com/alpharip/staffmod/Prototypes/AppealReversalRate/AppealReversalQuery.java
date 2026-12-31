package com.alpharip.staffmod.Prototypes.AppealReversalRate;

public final class AppealReversalQuery {
 private final long fromMillis,toMillis;private final String category;
 public AppealReversalQuery(long from,long to,String category){fromMillis=from;toMillis=to;this.category=category;}
 public static AppealReversalQuery all(){return new AppealReversalQuery(0,Long.MAX_VALUE,null);}
 public long getFromMillis(){return fromMillis;}public long getToMillis(){return toMillis;}public String getCategory(){return category;}
}
package com.alpharip.staffmod.Prototypes.AppealReopen;
public final class AppealReopenQuery {private final String appeal,requester,reviewer,text;private final AppealReopenStatus status;
 public AppealReopenQuery(String a,String r,String v,AppealReopenStatus s,String t){appeal=clean(a);requester=clean(r);reviewer=clean(v);status=s;text=clean(t).toLowerCase(java.util.Locale.ROOT);}
 private static String clean(String s){return s==null?"":s.trim();}public String getAppeal(){return appeal;}public String getRequester(){return requester;}public String getReviewer(){return reviewer;}public AppealReopenStatus getStatus(){return status;}public String getText(){return text;}}

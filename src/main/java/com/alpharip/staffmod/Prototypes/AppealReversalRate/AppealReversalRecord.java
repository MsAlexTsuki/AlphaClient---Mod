package com.alpharip.staffmod.Prototypes.AppealReversalRate;

public final class AppealReversalRecord {
 private final String recordId,appealId,category,reviewerId,note; private final long decidedAtMillis; private final boolean reversed;
 public AppealReversalRecord(String id,String appeal,long time,String category,String reviewer,boolean reversed,String note){
 recordId=id;appealId=appeal;decidedAtMillis=time;this.category=category;reviewerId=reviewer;this.reversed=reversed;this.note=note;}
 public String getRecordId(){return recordId;} public String getAppealId(){return appealId;} public long getDecidedAtMillis(){return decidedAtMillis;}
 public String getCategory(){return category;} public String getReviewerId(){return reviewerId;} public boolean isReversed(){return reversed;} public String getNote(){return note;}
}
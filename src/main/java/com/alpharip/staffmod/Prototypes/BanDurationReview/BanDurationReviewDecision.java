package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDurationReviewDecision {
 private final String reviewerId,note;private final BanDurationReviewStatus status;private final long decidedAtMillis;
 public BanDurationReviewDecision(String reviewerId,BanDurationReviewStatus status,String note,long decidedAtMillis){this.reviewerId=reviewerId;this.status=status;this.note=note;this.decidedAtMillis=decidedAtMillis;}
 public String getReviewerId(){return reviewerId;}public BanDurationReviewStatus getStatus(){return status;}public String getNote(){return note;}public long getDecidedAtMillis(){return decidedAtMillis;}
}

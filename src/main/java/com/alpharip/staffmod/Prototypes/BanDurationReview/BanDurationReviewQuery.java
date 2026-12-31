package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDurationReviewQuery {
 private final BanDurationReviewStatus status;private final String targetId,reasonCode,proposerId;
 public BanDurationReviewQuery(BanDurationReviewStatus status,String targetId,String reasonCode,String proposerId){this.status=status;this.targetId=targetId;this.reasonCode=reasonCode;this.proposerId=proposerId;}
 public BanDurationReviewStatus getStatus(){return status;}public String getTargetId(){return targetId;}public String getReasonCode(){return reasonCode;}public String getProposerId(){return proposerId;}
 public static BanDurationReviewQuery all(){return new BanDurationReviewQuery(null,null,null,null);}
}

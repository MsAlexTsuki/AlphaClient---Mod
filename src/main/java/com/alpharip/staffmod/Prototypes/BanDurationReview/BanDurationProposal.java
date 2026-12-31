package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDurationProposal {
 private final String proposalId,targetId,targetName,reasonCode,reasonDetails,proposerId;
 private final BanDuration requestedDuration; private final long createdAtMillis;
 public BanDurationProposal(String proposalId,String targetId,String targetName,String reasonCode,String reasonDetails,BanDuration requestedDuration,String proposerId,long createdAtMillis){
 this.proposalId=proposalId;this.targetId=targetId;this.targetName=targetName;this.reasonCode=reasonCode;this.reasonDetails=reasonDetails;this.requestedDuration=requestedDuration;this.proposerId=proposerId;this.createdAtMillis=createdAtMillis;}
 public String getProposalId(){return proposalId;} public String getTargetId(){return targetId;} public String getTargetName(){return targetName;}
 public String getReasonCode(){return reasonCode;} public String getReasonDetails(){return reasonDetails;} public BanDuration getRequestedDuration(){return requestedDuration;}
 public String getProposerId(){return proposerId;} public long getCreatedAtMillis(){return createdAtMillis;}
}

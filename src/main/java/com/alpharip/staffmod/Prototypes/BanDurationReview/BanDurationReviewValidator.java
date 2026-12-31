package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.ArrayList;import java.util.List;
public final class BanDurationReviewValidator {
 public BanDurationReviewValidation validate(BanDurationProposal p){List<BanDurationReviewIssue> x=new ArrayList<BanDurationReviewIssue>();
 if(p==null){x.add(new BanDurationReviewIssue("PROPOSAL_MISSING","Proposal is required."));return new BanDurationReviewValidation(x);}
 required(x,"PROPOSAL_ID",p.getProposalId(),"Proposal ID");required(x,"TARGET_ID",p.getTargetId(),"Target ID");
 required(x,"TARGET_NAME",p.getTargetName(),"Target name");required(x,"REASON_CODE",p.getReasonCode(),"Reason code");required(x,"PROPOSER_ID",p.getProposerId(),"Proposer ID");
 if(p.getRequestedDuration()==null)x.add(new BanDurationReviewIssue("DURATION_MISSING","Requested duration is required."));
 if(p.getCreatedAtMillis()<0L)x.add(new BanDurationReviewIssue("CREATED_AT_INVALID","Creation timestamp cannot be negative."));
 return new BanDurationReviewValidation(x);}
 public BanDurationReviewValidation validateDecision(BanDurationReviewDecision d,boolean noteRequired){List<BanDurationReviewIssue>x=new ArrayList<BanDurationReviewIssue>();
 if(d==null){x.add(new BanDurationReviewIssue("DECISION_MISSING","Review decision is required."));return new BanDurationReviewValidation(x);}
 required(x,"REVIEWER_ID",d.getReviewerId(),"Reviewer ID");
 if(d.getStatus()==null||d.getStatus()==BanDurationReviewStatus.PENDING)x.add(new BanDurationReviewIssue("DECISION_STATUS_INVALID","A final review action must approve, reject, or request changes."));
 if(noteRequired&&blank(d.getNote()))x.add(new BanDurationReviewIssue("REVIEW_NOTE_REQUIRED","A reviewer note is required."));
 if(d.getDecidedAtMillis()<0L)x.add(new BanDurationReviewIssue("DECIDED_AT_INVALID","Decision timestamp cannot be negative."));
 return new BanDurationReviewValidation(x);}
 private static void required(List<BanDurationReviewIssue>x,String code,String value,String label){if(blank(value))x.add(new BanDurationReviewIssue(code,label+" is required."));}
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
}

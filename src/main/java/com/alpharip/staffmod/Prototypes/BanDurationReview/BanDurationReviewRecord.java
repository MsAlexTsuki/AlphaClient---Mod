package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class BanDurationReviewRecord {
 private final BanDurationProposal proposal;private final List<BanDurationReviewDecision> decisions;private final BanDurationReviewStatus status;
 public BanDurationReviewRecord(BanDurationProposal proposal,List<BanDurationReviewDecision> decisions,BanDurationReviewStatus status){
 this.proposal=proposal;this.decisions=Collections.unmodifiableList(new ArrayList<BanDurationReviewDecision>(decisions));this.status=status;}
 public BanDurationProposal getProposal(){return proposal;}public List<BanDurationReviewDecision> getDecisions(){return decisions;}public BanDurationReviewStatus getStatus(){return status;}
 public BanDurationReviewDecision getLatestDecision(){return decisions.isEmpty()?null:decisions.get(decisions.size()-1);}
}

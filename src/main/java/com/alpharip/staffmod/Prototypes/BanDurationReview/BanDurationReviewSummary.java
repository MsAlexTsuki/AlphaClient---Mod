package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDurationReviewSummary {
 private final int total,pending,approved,rejected,changesRequested,permanentRequested;
 public BanDurationReviewSummary(int total,int pending,int approved,int rejected,int changesRequested,int permanentRequested){
 this.total=total;this.pending=pending;this.approved=approved;this.rejected=rejected;this.changesRequested=changesRequested;this.permanentRequested=permanentRequested;}
 public int getTotal(){return total;}public int getPending(){return pending;}public int getApproved(){return approved;}public int getRejected(){return rejected;}
 public int getChangesRequested(){return changesRequested;}public int getPermanentRequested(){return permanentRequested;}
}

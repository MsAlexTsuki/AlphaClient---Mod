package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDurationReviewReportFormatter {
 public String formatSummary(BanDurationReviewSummary s){if(s==null)return "No review summary available.";
 return "Ban duration review queue\nTotal: "+s.getTotal()+"\nPending: "+s.getPending()+"\nApproved: "+s.getApproved()+"\nRejected: "+s.getRejected()+"\nChanges requested: "+s.getChangesRequested()+"\nPermanent requests: "+s.getPermanentRequested();}
 public String formatRecord(BanDurationReviewRecord r){if(r==null)return "No review record available.";BanDurationProposal p=r.getProposal();
 StringBuilder b=new StringBuilder("Ban duration review\nID: ").append(p.getProposalId()).append("\nTarget: ").append(p.getTargetName()).append(" (").append(p.getTargetId()).append(")\nReason: ").append(p.getReasonCode()).append("\nRequested: ").append(p.getRequestedDuration().format()).append("\nProposed by: ").append(p.getProposerId()).append("\nStatus: ").append(r.getStatus());
 if(p.getReasonDetails()!=null&&!p.getReasonDetails().trim().isEmpty())b.append("\nDetails: ").append(p.getReasonDetails());
 for(BanDurationReviewDecision d:r.getDecisions())b.append("\n- ").append(d.getStatus()).append(" by ").append(d.getReviewerId()).append(": ").append(d.getNote()==null?"":d.getNote());
 return b.toString();}
}

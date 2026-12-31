package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.ArrayList;import java.util.List;
public final class BanDurationReviewFilter {
 public List<BanDurationReviewRecord> apply(BanDurationReviewSnapshot snapshot,BanDurationReviewQuery query){
 List<BanDurationReviewRecord> out=new ArrayList<BanDurationReviewRecord>();if(snapshot==null)return out;
 BanDurationReviewQuery q=query==null?BanDurationReviewQuery.all():query;
 for(BanDurationReviewRecord r:snapshot.getRecords()){BanDurationProposal v=r.getProposal();
 if(q.getStatus()!=null&&r.getStatus()!=q.getStatus())continue;if(q.getTargetId()!=null&&!q.getTargetId().equals(v.getTargetId()))continue;
 if(q.getReasonCode()!=null&&!q.getReasonCode().equals(v.getReasonCode()))continue;if(q.getProposerId()!=null&&!q.getProposerId().equals(v.getProposerId()))continue;out.add(r);}
 return out;}
}

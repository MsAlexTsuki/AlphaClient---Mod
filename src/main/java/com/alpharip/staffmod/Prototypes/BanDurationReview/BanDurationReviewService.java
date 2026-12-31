package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.ArrayList;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
/** In-memory review workflow only; it never issues or applies a punishment. */
public final class BanDurationReviewService {
 private final Map<String,BanDurationReviewRecord> records=new LinkedHashMap<String,BanDurationReviewRecord>();
 private final BanDurationReviewSettings settings;private final BanDurationReviewValidator validator;private final BanDurationGuidelineSet guidelines;private final BanDurationReviewHistory history;
 public BanDurationReviewService(BanDurationReviewSettings settings,BanDurationReviewValidator validator,BanDurationGuidelineSet guidelines,BanDurationReviewHistory history){
 if(settings==null||validator==null)throw new IllegalArgumentException("Settings and validator are required.");
 this.settings=settings;this.validator=validator;this.guidelines=guidelines==null?BanDurationGuidelineSet.empty():guidelines;
 this.history=history==null?new InMemoryBanDurationReviewHistory(settings.getMaximumHistoryEntries()):history;}
 public synchronized BanDurationReviewResult submit(BanDurationProposal proposal,long now){
 BanDurationReviewValidation v=validator.validate(proposal);if(!v.isValid())return new BanDurationReviewResult(false,"Proposal validation failed.",null,v);
 if(records.containsKey(proposal.getProposalId()))return failure("Proposal ID already exists.","DUPLICATE_PROPOSAL_ID");
 if(openCount()>=settings.getMaximumOpenReviews())return failure("Open review limit reached.","OPEN_REVIEW_LIMIT");
 BanDurationReviewRecord r=new BanDurationReviewRecord(proposal,new ArrayList<BanDurationReviewDecision>(),BanDurationReviewStatus.PENDING);records.put(proposal.getProposalId(),r);capture(r,now);
 return new BanDurationReviewResult(true,"Proposal added to the review queue.",r,v);}
 public synchronized BanDurationReviewResult decide(String id,BanDurationReviewDecision d,long now){
 BanDurationReviewRecord current=records.get(id);if(current==null)return failure("Proposal was not found.","PROPOSAL_NOT_FOUND");
 if(current.getStatus()!=BanDurationReviewStatus.PENDING&&current.getStatus()!=BanDurationReviewStatus.CHANGES_REQUESTED)return failure("This proposal is already finalized.","PROPOSAL_FINALIZED");
 BanDurationReviewValidation v=validator.validateDecision(d,settings.isReviewerNoteRequired());if(!v.isValid())return new BanDurationReviewResult(false,"Decision validation failed.",current,v);
 if(current.getProposal().getProposerId().equals(d.getReviewerId()))return failure("The proposer cannot review their own proposal.","SELF_REVIEW");
 List<BanDurationReviewDecision> ds=new ArrayList<BanDurationReviewDecision>(current.getDecisions());ds.add(d);
 BanDurationReviewRecord updated=new BanDurationReviewRecord(current.getProposal(),ds,d.getStatus());records.put(id,updated);capture(updated,now);
 return new BanDurationReviewResult(true,"Review decision recorded.",updated,v);}
 public synchronized BanDurationReviewSnapshot snapshot(){return new BanDurationReviewSnapshot(new ArrayList<BanDurationReviewRecord>(records.values()));}
 public synchronized BanDurationReviewRecord find(String id){return records.get(id);}
 public synchronized BanDurationReviewSummary summarize(){int pending=0,approved=0,rejected=0,changes=0,permanent=0;
 for(BanDurationReviewRecord r:records.values()){switch(r.getStatus()){case PENDING:pending++;break;case APPROVED:approved++;break;case REJECTED:rejected++;break;case CHANGES_REQUESTED:changes++;break;}
 if(r.getProposal().getRequestedDuration().isPermanent())permanent++;}
 return new BanDurationReviewSummary(records.size(),pending,approved,rejected,changes,permanent);}
 public synchronized BanDurationGuidelineAssessment assessGuideline(BanDurationProposal proposal){
 if(proposal==null||proposal.getRequestedDuration()==null)return new BanDurationGuidelineAssessment(BanDurationGuidelineAssessment.Status.NO_GUIDELINE,null,null);
 BanDurationGuideline g=guidelines.find(proposal.getReasonCode());
 if(g==null)return new BanDurationGuidelineAssessment(BanDurationGuidelineAssessment.Status.NO_GUIDELINE,null,proposal.getRequestedDuration());
 return new BanDurationGuidelineAssessment(g.contains(proposal.getRequestedDuration())?BanDurationGuidelineAssessment.Status.WITHIN_GUIDELINE:BanDurationGuidelineAssessment.Status.OUTSIDE_GUIDELINE,g,proposal.getRequestedDuration());}
 public synchronized BanDurationGuideline findGuideline(String reason){return guidelines.find(reason);}
 private int openCount(){int n=0;for(BanDurationReviewRecord r:records.values())if(r.getStatus()==BanDurationReviewStatus.PENDING||r.getStatus()==BanDurationReviewStatus.CHANGES_REQUESTED)n++;return n;}
 private void capture(BanDurationReviewRecord r,long now){if(history!=null)history.add(new BanDurationReviewEntry(r,now));}
 private static BanDurationReviewResult failure(String m,String c){List<BanDurationReviewIssue>x=new ArrayList<BanDurationReviewIssue>();x.add(new BanDurationReviewIssue(c,m));return new BanDurationReviewResult(false,m,null,new BanDurationReviewValidation(x));}
}

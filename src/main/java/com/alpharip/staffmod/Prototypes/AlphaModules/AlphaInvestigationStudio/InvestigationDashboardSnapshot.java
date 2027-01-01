package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable aggregate for a future StaffOps dashboard. */
public final class InvestigationDashboardSnapshot {
 private final List<InvestigationCase> cases;private final int open,inProgress,pendingReview,closed;
 public InvestigationDashboardSnapshot(List<InvestigationCase> source){List<InvestigationCase> copy=new ArrayList<InvestigationCase>(source==null?Collections.<InvestigationCase>emptyList():source);cases=Collections.unmodifiableList(copy);int o=0,p=0,r=0,c=0;for(InvestigationCase item:copy){switch(item.getStatus()){case OPEN:o++;break;case IN_PROGRESS:p++;break;case PENDING_REVIEW:r++;break;case CLOSED:case ARCHIVED:c++;break;default:break;}}open=o;inProgress=p;pendingReview=r;closed=c;}
 public List<InvestigationCase> getCases(){return cases;}public int getOpenCount(){return open;}public int getInProgressCount(){return inProgress;}public int getPendingReviewCount(){return pendingReview;}public int getClosedCount(){return closed;}
}

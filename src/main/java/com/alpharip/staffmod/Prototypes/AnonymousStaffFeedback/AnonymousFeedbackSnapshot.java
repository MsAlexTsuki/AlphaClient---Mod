package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

import java.util.*;
public final class AnonymousFeedbackSnapshot {
 private final int total,newCount,reviewCount,resolvedCount;
 public AnonymousFeedbackSnapshot(List<AnonymousFeedbackEntry> entries){
  int total=0,n=0,r=0,d=0;if(entries!=null)for(AnonymousFeedbackEntry e:entries){if(e==null)continue;total++;if(e.getStatus()==FeedbackStatus.NEW)n++;if(e.getStatus()==FeedbackStatus.UNDER_REVIEW||e.getStatus()==FeedbackStatus.ACTION_REQUIRED)r++;if(e.getStatus()==FeedbackStatus.RESOLVED)d++;}
  this.total=total;newCount=n;reviewCount=r;resolvedCount=d;
 }
 public int getTotal(){return total;} public int getNewCount(){return newCount;} public int getReviewCount(){return reviewCount;} public int getResolvedCount(){return resolvedCount;}
}

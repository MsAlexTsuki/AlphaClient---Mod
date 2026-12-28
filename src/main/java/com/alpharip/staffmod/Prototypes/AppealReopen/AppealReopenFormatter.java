package com.alpharip.staffmod.Prototypes.AppealReopen;
public final class AppealReopenFormatter {public String format(AppealReopenCase x){return x==null?"Appeal reopen request: unavailable":"Appeal "+x.getAppealId()+" | "+x.getStatus()+" | Requester "+x.getRequesterId()+" | Reviewer "+(x.getReviewerId().isEmpty()?"unassigned":x.getReviewerId());}}

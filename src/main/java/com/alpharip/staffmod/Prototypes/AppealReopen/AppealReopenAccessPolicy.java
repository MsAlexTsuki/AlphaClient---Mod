package com.alpharip.staffmod.Prototypes.AppealReopen;
/** Must delegate to authoritative staff permissions; supplied IDs are not authentication. */ public interface AppealReopenAccessPolicy {
 boolean canRequest(String actor,String appeal);boolean canView(String actor,String appeal);boolean canReview(String actor,String request);boolean canWithdraw(String actor,String request);}

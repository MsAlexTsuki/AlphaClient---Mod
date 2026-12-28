package com.alpharip.staffmod.Prototypes.AppealReopen;
/** Typed request input. */ public final class AppealReopenRequest {private final String appealId,requesterId,reason;
 public AppealReopenRequest(String a,String r,String why){appealId=a;requesterId=r;reason=why;}public String getAppealId(){return appealId;}public String getRequesterId(){return requesterId;}public String getReason(){return reason;}}

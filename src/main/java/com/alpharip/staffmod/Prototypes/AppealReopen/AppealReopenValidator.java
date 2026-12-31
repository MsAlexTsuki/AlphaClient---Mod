package com.alpharip.staffmod.Prototypes.AppealReopen;
public final class AppealReopenValidator {public String validate(AppealReopenRequest r,AppealReopenSettings s){if(r==null)return "Request required";
 if(blank(r.getAppealId())||r.getAppealId().trim().length()>128)return "Appeal ID required (max 128)";if(blank(r.getRequesterId())||r.getRequesterId().trim().length()>64)return "Requester ID required (max 64)";return reason(r.getReason(),s);}
 public String reason(String v,AppealReopenSettings s){if(blank(v))return "Reason required";return v.trim().length()>s.getReasonLimit()?"Reason exceeds configured limit":null;}
 public String note(String v,AppealReopenSettings s){if(blank(v))return "Note required";return v.trim().length()>s.getNoteLimit()?"Note exceeds configured limit":null;}private boolean blank(String s){return s==null||s.trim().isEmpty();}}

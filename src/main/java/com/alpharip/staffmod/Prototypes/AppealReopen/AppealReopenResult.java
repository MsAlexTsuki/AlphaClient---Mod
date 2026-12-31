package com.alpharip.staffmod.Prototypes.AppealReopen;
public final class AppealReopenResult {public enum Code{CREATED,UPDATED,INVALID,DENIED,NOT_FOUND,CONFLICT,DISABLED,STORAGE_ERROR}
 private final Code code;private final String id,message;public AppealReopenResult(Code c,String id,String m){if(c==null)throw new IllegalArgumentException("code");code=c;this.id=id;message=m==null?"":m;}
 public Code getCode(){return code;}public String getRequestId(){return id;}public String getMessage(){return message;}public boolean isAccepted(){return code==Code.CREATED||code==Code.UPDATED;}}

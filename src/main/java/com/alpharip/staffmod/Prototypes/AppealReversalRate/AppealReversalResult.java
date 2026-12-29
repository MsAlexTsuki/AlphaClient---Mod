package com.alpharip.staffmod.Prototypes.AppealReversalRate;

public final class AppealReversalResult {
 public enum Code{ACCEPTED,INVALID,DUPLICATE,DISABLED}
 private final Code code;private final String message;
 private AppealReversalResult(Code c,String m){code=c;message=m;}
 public static AppealReversalResult of(Code c,String m){return new AppealReversalResult(c,m);}
 public Code getCode(){return code;}public String getMessage(){return message;}public boolean isAccepted(){return code==Code.ACCEPTED;}
}
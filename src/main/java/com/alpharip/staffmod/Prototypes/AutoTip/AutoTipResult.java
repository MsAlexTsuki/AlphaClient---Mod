package com.alpharip.staffmod.autotip;

public final class AutoTipResult {
 private final AutoTipResultCode code; private final String message;
 public AutoTipResult(AutoTipResultCode c,String m){code=c;message=m;}
 public boolean isSuccess(){return code==AutoTipResultCode.SUCCESS;} public AutoTipResultCode getCode(){return code;} public String getMessage(){return message;}
}

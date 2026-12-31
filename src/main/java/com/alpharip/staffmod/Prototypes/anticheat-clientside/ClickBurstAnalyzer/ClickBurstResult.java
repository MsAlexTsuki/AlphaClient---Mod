package com.alpharip.staffmod.clickburstanalyzer;

/** Operation result with optional analysis payload. */
public final class ClickBurstResult {
 private final ClickBurstResultCode code; private final String message; private final ClickBurstAnalysis analysis;
 public ClickBurstResult(ClickBurstResultCode code,String message,ClickBurstAnalysis analysis){this.code=code;this.message=message==null?"":message;this.analysis=analysis;}
 public ClickBurstResultCode getCode(){return code;} public String getMessage(){return message;} public ClickBurstAnalysis getAnalysis(){return analysis;} public boolean isAccepted(){return code==ClickBurstResultCode.ACCEPTED;}
}

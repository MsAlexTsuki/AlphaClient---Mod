package com.alpharip.staffmod.clickintervalanalyzer;
public final class ClickIntervalResult {
 private final ClickIntervalResultCode code;private final String message;private final ClickIntervalAnalysis analysis;
 public ClickIntervalResult(ClickIntervalResultCode code,String message,ClickIntervalAnalysis analysis){this.code=code;this.message=message;this.analysis=analysis;}
 public ClickIntervalResultCode getCode(){return code;}public String getMessage(){return message;}public ClickIntervalAnalysis getAnalysis(){return analysis;}public boolean isAccepted(){return code==ClickIntervalResultCode.ACCEPTED;}
}
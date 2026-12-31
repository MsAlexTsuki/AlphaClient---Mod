package com.alpharip.staffmod.clickconsistencianalyzer;

/** Operation result with optional analysis payload. */
public final class ClickConsistencyResult {
 private final ClickConsistencyResultCode code;private final String message;private final ClickConsistencyAnalysis analysis;
 public ClickConsistencyResult(ClickConsistencyResultCode code,String message,ClickConsistencyAnalysis analysis){this.code=code;this.message=message==null?"":message;this.analysis=analysis;}
 public ClickConsistencyResultCode getCode(){return code;}public String getMessage(){return message;}public ClickConsistencyAnalysis getAnalysis(){return analysis;}public boolean isAccepted(){return code==ClickConsistencyResultCode.ACCEPTED;}
}

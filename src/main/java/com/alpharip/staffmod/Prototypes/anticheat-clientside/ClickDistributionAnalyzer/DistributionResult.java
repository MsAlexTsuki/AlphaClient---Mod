package com.alpharip.staffmod.clickdistributionanalyzer;

/** Operation result and optional analysis payload. */
public final class DistributionResult {private final DistributionResultCode code;private final String message;private final DistributionAnalysis analysis;public DistributionResult(DistributionResultCode c,String m,DistributionAnalysis a){code=c;message=m;analysis=a;}public DistributionResultCode getCode(){return code;}public String getMessage(){return message;}public DistributionAnalysis getAnalysis(){return analysis;}public boolean isAccepted(){return code==DistributionResultCode.ACCEPTED;}}

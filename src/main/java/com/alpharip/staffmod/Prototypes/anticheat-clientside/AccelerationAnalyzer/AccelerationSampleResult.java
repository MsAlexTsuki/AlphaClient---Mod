package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
public final class AccelerationSampleResult {
 public enum Code { ACCEPTED, INVALID, DISABLED, CAPACITY_REACHED, OUT_OF_ORDER }
 private final Code code;private final String sampleId,message;
 public AccelerationSampleResult(Code c,String id,String m){if(c==null)throw new IllegalArgumentException("Code required");code=c;sampleId=id;message=m==null?"":m;}
 public Code getCode(){return code;}public String getSampleId(){return sampleId;}public String getMessage(){return message;}
 public boolean isAccepted(){return code==Code.ACCEPTED;}
}

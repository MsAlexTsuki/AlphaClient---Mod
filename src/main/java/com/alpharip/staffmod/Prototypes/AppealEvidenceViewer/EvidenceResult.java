package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
public final class EvidenceResult {
 public enum Code { ADDED, UPDATED, DISABLED, INVALID, DENIED, NOT_FOUND, CONFLICT, STORAGE_ERROR }
 private final Code code;private final String evidenceId,message;
 public EvidenceResult(Code c,String id,String m){if(c==null)throw new IllegalArgumentException("Code required");code=c;evidenceId=id;message=m==null?"":m;}
 public Code getCode(){return code;}public String getEvidenceId(){return evidenceId;}public String getMessage(){return message;}
 public boolean isSuccess(){return code==Code.ADDED||code==Code.UPDATED;}
}

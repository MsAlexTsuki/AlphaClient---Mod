package com.alpharip.staffmod.Prototypes.AppealEscalation;
public final class AppealEscalationResult {
 public enum Code { CREATED, UPDATED, DISABLED, INVALID, DENIED, NOT_FOUND, CONFLICT, STORAGE_ERROR }
 private final Code code;private final String escalationId,message;
 public AppealEscalationResult(Code code,String id,String message){if(code==null)throw new IllegalArgumentException("Code required");this.code=code;escalationId=id;this.message=message==null?"":message;}
 public Code getCode(){return code;}public String getEscalationId(){return escalationId;}public String getMessage(){return message;}
 public boolean isSuccess(){return code==Code.CREATED||code==Code.UPDATED;}
}

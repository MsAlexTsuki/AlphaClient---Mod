package com.alpharip.staffmod.Prototypes.AppealAssignment;

public final class AppealAssignmentResult {
 public enum Code { ASSIGNED, DISABLED, INVALID, DENIED, ALREADY_ASSIGNED, NOT_FOUND, STORAGE_ERROR }
 private final Code code; private final String assignmentId,detail;
 public AppealAssignmentResult(Code code,String id,String detail){this.code=code;assignmentId=id;this.detail=detail;}
 public Code getCode(){return code;} public String getAssignmentId(){return assignmentId;} public String getDetail(){return detail;}
}

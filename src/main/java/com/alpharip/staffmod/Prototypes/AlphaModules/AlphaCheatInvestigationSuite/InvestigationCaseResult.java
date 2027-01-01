package com.alpharip.staffmod.alphacheatinvestigationsuite;

public final class InvestigationCaseResult {
 private final InvestigationCaseResultCode code; private final InvestigationCase value; private final String message;
 public InvestigationCaseResult(InvestigationCaseResultCode code,InvestigationCase value,String message){this.code=code;this.value=value;this.message=message;} public InvestigationCaseResultCode getCode(){return code;} public InvestigationCase getCase(){return value;} public String getMessage(){return message;} public boolean isSuccessful(){return code==InvestigationCaseResultCode.CREATED||code==InvestigationCaseResultCode.UPDATED;}
}

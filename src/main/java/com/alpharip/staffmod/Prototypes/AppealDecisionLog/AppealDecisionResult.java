package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
public final class AppealDecisionResult {
    public enum Code { RECORDED, DISABLED, INVALID, DENIED, NOT_FOUND, STORAGE_ERROR }
    private final Code code; private final String entryId, message;
    public AppealDecisionResult(Code code, String entryId, String message) {
        if(code==null) throw new IllegalArgumentException("code required");
        this.code=code; this.entryId=entryId; this.message=message==null?"":message;
    }
    public Code getCode(){return code;}
    public String getEntryId(){return entryId;}
    public String getMessage(){return message;}
    public boolean isRecorded(){return code==Code.RECORDED;}
}

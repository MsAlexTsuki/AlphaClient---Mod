package com.alpharip.staffmod.Prototypes.BanManager;

/** Operation result without exceptions for expected validation or state conflicts. */
public final class BanManagerResult {
    private final boolean success; private final String code,message; private final BanRecord record; private final BanManagerValidation validation;
    public BanManagerResult(boolean success,String code,String message,BanRecord record,BanManagerValidation validation){
        this.success=success;this.code=code;this.message=message;this.record=record;this.validation=validation;
    }
    public boolean isSuccess(){return success;} public String getCode(){return code;} public String getMessage(){return message;}
    public BanRecord getRecord(){return record;} public BanManagerValidation getValidation(){return validation;}
}

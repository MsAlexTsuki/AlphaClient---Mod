package com.alpharip.staffmod.Prototypes.BedStatusHUD;
/** Result of an explicit settings-service update. */
public final class BedStatusHUDResult {
 private final boolean successful;private final String code,message;private final BedStatusHUDValidation validation;private final BedStatusHUDSnapshot snapshot;
 public BedStatusHUDResult(boolean ok,String code,String message,BedStatusHUDValidation validation,BedStatusHUDSnapshot snapshot){this.successful=ok;this.code=code==null?"UNKNOWN":code;this.message=message==null?"":message;this.validation=validation;this.snapshot=snapshot;}
 public boolean isSuccessful(){return successful;}public String getCode(){return code;}public String getMessage(){return message;}public BedStatusHUDValidation getValidation(){return validation;}public BedStatusHUDSnapshot getSnapshot(){return snapshot;}
}
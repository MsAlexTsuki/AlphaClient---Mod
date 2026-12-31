package com.alpharip.staffmod.Prototypes.BedStatusHUD;
/** One structured validation diagnostic. */
public final class BedStatusHUDIssue {
 private final String code,message;
 public BedStatusHUDIssue(String code,String message){this.code=code==null?"UNKNOWN":code;this.message=message==null?"":message;}
 public String getCode(){return code;}public String getMessage(){return message;}
}
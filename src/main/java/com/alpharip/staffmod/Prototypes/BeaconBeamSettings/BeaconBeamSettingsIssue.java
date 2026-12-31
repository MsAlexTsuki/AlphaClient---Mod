package com.alpharip.staffmod.Prototypes.BeaconBeamSettings;
/** One structured validation diagnostic. */
public final class BeaconBeamSettingsIssue {
 private final String code,message;
 public BeaconBeamSettingsIssue(String code,String message){this.code=code==null?"UNKNOWN":code;this.message=message==null?"":message;}
 public String getCode(){return code;}public String getMessage(){return message;}
}
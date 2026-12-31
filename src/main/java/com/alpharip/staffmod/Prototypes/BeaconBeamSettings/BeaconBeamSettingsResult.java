package com.alpharip.staffmod.Prototypes.BeaconBeamSettings;
/** Outcome of an explicit settings update. */
public final class BeaconBeamSettingsResult {
 private final boolean successful;private final String code,message;private final BeaconBeamSettingsValidation validation;private final BeaconBeamSettingsSnapshot snapshot;
 public BeaconBeamSettingsResult(boolean ok,String code,String message,BeaconBeamSettingsValidation validation,BeaconBeamSettingsSnapshot snapshot){this.successful=ok;this.code=code==null?"UNKNOWN":code;this.message=message==null?"":message;this.validation=validation;this.snapshot=snapshot;}
 public boolean isSuccessful(){return successful;}public String getCode(){return code;}public String getMessage(){return message;}public BeaconBeamSettingsValidation getValidation(){return validation;}public BeaconBeamSettingsSnapshot getSnapshot(){return snapshot;}
}
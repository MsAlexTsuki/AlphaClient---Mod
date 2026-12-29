package com.alpharip.staffmod.automaticminecraftusernameupdates;

/** Immutable result for one observation attempt. */
public final class UsernameUpdateResult {
 private final UsernameUpdateResultCode code;private final UsernameUpdateRecord record;private final String message;
 public UsernameUpdateResult(UsernameUpdateResultCode code,UsernameUpdateRecord record,String message){this.code=code;this.record=record;this.message=message;}
 public static UsernameUpdateResult disabled(){return new UsernameUpdateResult(UsernameUpdateResultCode.DISABLED,null,"Feature is disabled.");}
 public UsernameUpdateResultCode getCode(){return code;}public UsernameUpdateRecord getRecord(){return record;}public String getMessage(){return message;}public boolean isChanged(){return code==UsernameUpdateResultCode.UPDATED;}
}

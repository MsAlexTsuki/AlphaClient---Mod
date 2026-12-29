package com.alpharip.staffmod.automaticminecraftusernameupdates;

/** Timestamped local diagnostic event for the observation lifecycle. */
public final class UsernameUpdateEvent {
 private final UsernameUpdateResultCode code;private final String accountKey,message;private final long timestamp;
 public UsernameUpdateEvent(UsernameUpdateResultCode code,String accountKey,String message,long timestamp){this.code=code;this.accountKey=accountKey;this.message=message;this.timestamp=timestamp;}
 public UsernameUpdateResultCode getCode(){return code;}public String getAccountKey(){return accountKey;}public String getMessage(){return message;}public long getTimestamp(){return timestamp;}
}

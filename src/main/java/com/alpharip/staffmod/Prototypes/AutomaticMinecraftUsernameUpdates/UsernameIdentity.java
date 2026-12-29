package com.alpharip.staffmod.automaticminecraftusernameupdates;

/** Latest username value supplied for one caller-defined account key. */
public final class UsernameIdentity {
 private final String accountKey,username;private final long observedAt;
 public UsernameIdentity(String accountKey,String username,long observedAt){this.accountKey=accountKey;this.username=username;this.observedAt=observedAt;}
 public String getAccountKey(){return accountKey;}public String getUsername(){return username;}public long getObservedAt(){return observedAt;}
}

package com.alpharip.staffmod.automaticminecraftusernameupdates;

/** Caller-supplied account identity and username observation; no lookup occurs here. */
public final class UsernameUpdateContext {
 private final String accountKey,username;private final long observedAt;
 public UsernameUpdateContext(String accountKey,String username,long observedAt){this.accountKey=accountKey;this.username=username;this.observedAt=observedAt;}
 public String getAccountKey(){return accountKey;}public String getUsername(){return username;}public long getObservedAt(){return observedAt;}
}

package com.alpharip.staffmod.automaticminecraftusernameupdates;

/** Immutable record of a username transition supplied by an external caller. */
public final class UsernameUpdateRecord {
 private final String id,accountKey,previousUsername,currentUsername;private final long changedAt;
 public UsernameUpdateRecord(String id,String accountKey,String previousUsername,String currentUsername,long changedAt){this.id=id;this.accountKey=accountKey;this.previousUsername=previousUsername;this.currentUsername=currentUsername;this.changedAt=changedAt;}
 public String getId(){return id;}public String getAccountKey(){return accountKey;}public String getPreviousUsername(){return previousUsername;}public String getCurrentUsername(){return currentUsername;}public long getChangedAt(){return changedAt;}
}

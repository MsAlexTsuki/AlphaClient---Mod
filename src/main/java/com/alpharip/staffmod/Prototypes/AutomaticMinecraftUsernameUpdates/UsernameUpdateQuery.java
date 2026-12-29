package com.alpharip.staffmod.automaticminecraftusernameupdates;

/** Optional query criteria for local username-change history. */
public final class UsernameUpdateQuery {
 private final String accountKey,text;private final Long fromInclusive,toInclusive;
 public UsernameUpdateQuery(String accountKey,String text,Long fromInclusive,Long toInclusive){this.accountKey=accountKey;this.text=text;this.fromInclusive=fromInclusive;this.toInclusive=toInclusive;}
 public String getAccountKey(){return accountKey;}public String getText(){return text;}public Long getFromInclusive(){return fromInclusive;}public Long getToInclusive(){return toInclusive;}
}

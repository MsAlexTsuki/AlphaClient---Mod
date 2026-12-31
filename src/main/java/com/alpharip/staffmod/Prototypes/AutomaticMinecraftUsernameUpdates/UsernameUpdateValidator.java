package com.alpharip.staffmod.automaticminecraftusernameupdates;

/** Validates only caller-supplied identity keys, usernames and timestamps. */
public final class UsernameUpdateValidator {
 public UsernameUpdateResultCode validate(UsernameUpdateContext c){if(c==null||c.getAccountKey()==null||c.getAccountKey().trim().isEmpty())return UsernameUpdateResultCode.INVALID_ACCOUNT_KEY;if(c.getUsername()==null||c.getUsername().trim().isEmpty())return UsernameUpdateResultCode.INVALID_USERNAME;if(c.getObservedAt()<0L)return UsernameUpdateResultCode.INVALID_TIMESTAMP;return null;}
}

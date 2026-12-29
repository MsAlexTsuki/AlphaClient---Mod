package com.alpharip.staffmod.automaticminecraftusernameupdates;

import java.text.SimpleDateFormat;import java.util.Date;import java.util.Locale;
/** Plain-text formatter; timestamp display uses the host default timezone. */
public final class UsernameUpdateFormatter {
 private final SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss",Locale.ROOT);
 public synchronized String format(UsernameUpdateRecord r){if(r==null)return "No username update record.";return r.getPreviousUsername()+" -> "+r.getCurrentUsername()+" (account="+r.getAccountKey()+", at="+format.format(new Date(r.getChangedAt()))+")";}
}

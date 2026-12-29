package com.alpharip.staffmod.automaticreadymessage;

public final class ReadyMessageValidator { public boolean valid(ReadyContext c){return c!=null&&text(c.getPlayerName())&&text(c.getActivityKey())&&c.getTimestamp()>=0L;} public boolean validTemplate(String s){return text(s)&&s.length()<=256&&!s.contains("\n")&&!s.contains("\r");} private boolean text(String s){return s!=null&&!s.trim().isEmpty();} }

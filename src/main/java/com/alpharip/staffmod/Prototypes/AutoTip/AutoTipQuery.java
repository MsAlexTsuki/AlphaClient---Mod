package com.alpharip.staffmod.autotip;

public final class AutoTipQuery {
 private final String serverId,text;
 public AutoTipQuery(String serverId,String text){this.serverId=serverId;this.text=text;}
 public String getServerId(){return serverId;} public String getText(){return text;}
}

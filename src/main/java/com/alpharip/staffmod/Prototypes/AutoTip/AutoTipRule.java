package com.alpharip.staffmod.autotip;

/** Explicitly configured per-server command and interval. */
public final class AutoTipRule {
 private final String id,serverId,command; private final long intervalMillis; private final boolean enabled;
 public AutoTipRule(String id,String serverId,String command,long intervalMillis,boolean enabled){this.id=id;this.serverId=serverId;this.command=command;this.intervalMillis=intervalMillis;this.enabled=enabled;}
 public String getId(){return id;} public String getServerId(){return serverId;} public String getCommand(){return command;}
 public long getIntervalMillis(){return intervalMillis;} public boolean isEnabled(){return enabled;}
}

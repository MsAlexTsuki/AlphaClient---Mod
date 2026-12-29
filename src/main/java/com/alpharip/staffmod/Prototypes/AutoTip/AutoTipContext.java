package com.alpharip.staffmod.autotip;

/** Server identity and timestamp supplied by a future host adapter. */
public final class AutoTipContext {
 private final String serverId; private final long nowMillis;
 public AutoTipContext(String serverId,long nowMillis){this.serverId=serverId;this.nowMillis=nowMillis;}
 public String getServerId(){return serverId;} public long getNowMillis(){return nowMillis;}
}

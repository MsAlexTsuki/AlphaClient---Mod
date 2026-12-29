package com.alpharip.staffmod.autocommandsonjoin;

/** Server identity supplied by a future join-event adapter. */
public final class JoinContext {
 private final String server;
 public JoinContext(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("server");server=s.trim();}
 public String getServer(){return server;}
}
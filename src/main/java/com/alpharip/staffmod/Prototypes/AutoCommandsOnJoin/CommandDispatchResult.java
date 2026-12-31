package com.alpharip.staffmod.autocommandsonjoin;

public final class CommandDispatchResult {
 private final boolean accepted;private final String detail;
 public CommandDispatchResult(boolean a,String d){accepted=a;detail=d==null?"":d;}
 public boolean isAccepted(){return accepted;}public String getDetail(){return detail;}
}
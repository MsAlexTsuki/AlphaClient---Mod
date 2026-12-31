package com.alpharip.staffmod.autocommandsonjoin;

/** Immutable command entry; duplicate commands are intentionally retained. */
public final class AutoCommand {
 private final String serverKey,command; private final long sequence;
 public AutoCommand(String serverKey,String command,long sequence){this.serverKey=serverKey;this.command=command;this.sequence=sequence;}
 public String getServerKey(){return serverKey;} public String getCommand(){return command;} public long getSequence(){return sequence;}
}
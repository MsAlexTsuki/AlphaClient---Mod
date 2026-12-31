package com.alpharip.staffmod.autocommandsonjoin;

public final class AutoCommandValidator {
 public String validateServer(String s){return s==null||s.trim().isEmpty()?"Server identifier is required.":null;}
 public String validateCommand(String c){if(c==null||c.trim().isEmpty())return "Command is required.";return c.trim().startsWith("/")?null:"Command must start with /.";}
}
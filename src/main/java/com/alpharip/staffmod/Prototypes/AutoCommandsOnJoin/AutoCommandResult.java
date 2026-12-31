package com.alpharip.staffmod.autocommandsonjoin;

public final class AutoCommandResult {
 private final boolean accepted;private final String message;
 private AutoCommandResult(boolean a,String m){accepted=a;message=m;}
 public static AutoCommandResult accepted(){return new AutoCommandResult(true,"Accepted");}
 public static AutoCommandResult rejected(String m){return new AutoCommandResult(false,m);}
 public boolean isAccepted(){return accepted;} public String getMessage(){return message;}
}
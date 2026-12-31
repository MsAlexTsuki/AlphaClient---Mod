package com.alpharip.staffmod.autotip;

public final class AutoTipDispatchResult {
 private final boolean accepted; private final String message;
 public AutoTipDispatchResult(boolean accepted,String message){this.accepted=accepted;this.message=message;}
 public boolean isAccepted(){return accepted;} public String getMessage(){return message;}
}

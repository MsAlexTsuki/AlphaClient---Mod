package com.alpharip.staffmod.autotip;

public final class AutoTipValidator {
 public boolean isValid(AutoTipRule r){return r!=null&&valid(r.getId())&&valid(r.getServerId())&&valid(r.getCommand())&&r.getCommand().startsWith("/")&&r.getIntervalMillis()>0L;}
 private boolean valid(String s){return s!=null&&!s.trim().isEmpty();}
}

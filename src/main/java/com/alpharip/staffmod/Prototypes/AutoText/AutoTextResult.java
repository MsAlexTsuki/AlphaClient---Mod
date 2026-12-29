package com.alpharip.staffmod.autotext;

public final class AutoTextResult {
 private final boolean success;private final String message;
 private AutoTextResult(boolean s,String m){success=s;message=m;}
 public static AutoTextResult success(String m){return new AutoTextResult(true,m);}
 public static AutoTextResult failure(String m){return new AutoTextResult(false,m);}
 public boolean isSuccess(){return success;}public String getMessage(){return message;}
}
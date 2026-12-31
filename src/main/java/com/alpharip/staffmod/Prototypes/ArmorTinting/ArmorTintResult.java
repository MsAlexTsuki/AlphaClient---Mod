package com.alpharip.staffmod.armortinting;
public final class ArmorTintResult {
 private final boolean success;private final String message;private final ArmorTintProfile profile;
 private ArmorTintResult(boolean s,String m,ArmorTintProfile p){success=s;message=m;profile=p;}
 public static ArmorTintResult success(String m,ArmorTintProfile p){return new ArmorTintResult(true,m,p);}public static ArmorTintResult failure(String m){return new ArmorTintResult(false,m,null);}
 public boolean isSuccess(){return success;}public String getMessage(){return message;}public ArmorTintProfile getProfile(){return profile;}
}
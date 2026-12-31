package com.alpharip.staffmod.Prototypes.backup.BackupRestoreTest;
import java.nio.charset.StandardCharsets;import java.security.*;
public final class BackupArchiveChecksum {
 private BackupArchiveChecksum(){}
 public static String sha256(String s){try{byte[] d=MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));StringBuilder b=new StringBuilder();for(byte x:d)b.append(String.format("%02x",x&255));return b.toString();}catch(NoSuchAlgorithmException e){throw new IllegalStateException(e);}}
 public static boolean matches(String s,String h){return h!=null&&sha256(s).equalsIgnoreCase(h);}
}
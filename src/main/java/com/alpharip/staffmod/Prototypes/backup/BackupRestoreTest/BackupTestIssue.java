package com.alpharip.staffmod.Prototypes.backup.BackupRestoreTest;
public final class BackupTestIssue {
 private final String code,message;
 public BackupTestIssue(String c,String m){if(c==null||m==null)throw new IllegalArgumentException("Issue fields required.");code=c;message=m;}
 public String getCode(){return code;} public String getMessage(){return message;}
 @Override public String toString(){return code+": "+message;}
}
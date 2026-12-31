package com.alpharip.staffmod.Prototypes.BackUpMinecraftOptions;
public final class BackupResult {private final BackupResultCode code;private final String message;private final BackupRecord backup;
 public BackupResult(BackupResultCode c,String m,BackupRecord b){if(c==null)throw new IllegalArgumentException("Code required");code=c;message=m==null?"":m;backup=b;}
 public BackupResultCode getCode(){return code;}public String getMessage(){return message;}public BackupRecord getBackup(){return backup;}public boolean isSuccess(){return code==BackupResultCode.SUCCESS;}
}
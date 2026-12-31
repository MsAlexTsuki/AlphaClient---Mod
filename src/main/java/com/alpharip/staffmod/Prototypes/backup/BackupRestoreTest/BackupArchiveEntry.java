package com.alpharip.staffmod.Prototypes.backup.BackupRestoreTest;
public final class BackupArchiveEntry {
 private final String path,content,checksum;
 public BackupArchiveEntry(String p,String c,String h){if(p==null||c==null||h==null)throw new IllegalArgumentException("Entry fields required.");path=p;content=c;checksum=h;}
 public String getPath(){return path;} public String getContent(){return content;} public String getChecksum(){return checksum;}
}
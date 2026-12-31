package com.alpharip.staffmod.Prototypes.backup.BackupRestoreTest;
public final class BackupTestSettings {
 private final int maxPayload,maxEntries,maxPath,maxEntry;
 public BackupTestSettings(int p,int e,int path,int entry){if(p<128||e<1||path<1||entry<1)throw new IllegalArgumentException("Invalid limits.");maxPayload=p;maxEntries=e;maxPath=path;maxEntry=entry;}
 public static BackupTestSettings defaults(){return new BackupTestSettings(2000000,2048,240,512000);}
 public int getMaxPayload(){return maxPayload;} public int getMaxEntries(){return maxEntries;} public int getMaxPath(){return maxPath;} public int getMaxEntry(){return maxEntry;}
}
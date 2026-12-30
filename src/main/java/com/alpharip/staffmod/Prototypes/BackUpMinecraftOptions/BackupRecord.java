package com.alpharip.staffmod.Prototypes.BackUpMinecraftOptions;
public final class BackupRecord {private final String id,name,checksum;private final OptionSnapshot snapshot;private final long createdAt;
 public BackupRecord(String i,String n,OptionSnapshot s,String c,long t){if(i==null||i.trim().isEmpty()||n==null||s==null||c==null)throw new IllegalArgumentException("Incomplete backup");id=i;name=n;snapshot=s;checksum=c;createdAt=t;}
 public String getId(){return id;}public String getName(){return name;}public OptionSnapshot getSnapshot(){return snapshot;}public String getChecksum(){return checksum;}public long getCreatedAt(){return createdAt;}
}
package com.alpharip.staffmod.Prototypes.backup.BackupRestoreTest;
import java.util.*;
public final class BackupArchive {
 private final int version;private final String id,checksum;private final List<BackupArchiveEntry> entries;
 public BackupArchive(int v,String i,List<BackupArchiveEntry> e,String h){version=v;id=i;entries=Collections.unmodifiableList(new ArrayList<BackupArchiveEntry>(e));checksum=h;}
 public int getVersion(){return version;}public String getId(){return id;}public List<BackupArchiveEntry> getEntries(){return entries;}public String getChecksum(){return checksum;}
}
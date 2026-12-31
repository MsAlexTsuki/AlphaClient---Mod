package com.alpharip.staffmod.Prototypes.BackUpMinecraftOptions;
import java.util.*;
public final class InMemoryBackupRepository implements BackupRepository {private final Map<String,BackupRecord> records=new LinkedHashMap<String,BackupRecord>();
 public synchronized boolean add(BackupRecord r,int max){if(r==null||records.containsKey(r.getId())||max<1||records.size()>=max)return false;records.put(r.getId(),r);return true;}
 public synchronized BackupRecord find(String id){return records.get(id);}public synchronized List<BackupRecord> list(){List<BackupRecord>c=new ArrayList<BackupRecord>(records.values());Collections.reverse(c);return Collections.unmodifiableList(c);}public synchronized boolean remove(String id){return records.remove(id)!=null;}public synchronized void clear(){records.clear();}
}
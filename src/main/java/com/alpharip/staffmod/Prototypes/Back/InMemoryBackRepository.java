package com.alpharip.staffmod.Prototypes.Back;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Synchronized process-local record store. */
public final class InMemoryBackRepository implements BackRepository {
 private final Map<String,BackRecord> records=new LinkedHashMap<String,BackRecord>();
 public synchronized boolean add(BackRecord r,int max){if(r==null||records.containsKey(r.getId())||records.size()>=max)return false;records.put(r.getId(),r);return true;}
 public synchronized BackRecord find(String id){return records.get(id);}
 public synchronized List<BackRecord> all(){return Collections.unmodifiableList(new ArrayList<BackRecord>(records.values()));}
 public synchronized boolean remove(String id){return records.remove(id)!=null;}
 public synchronized void clear(){records.clear();}
}
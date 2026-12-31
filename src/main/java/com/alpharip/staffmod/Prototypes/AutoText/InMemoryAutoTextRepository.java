package com.alpharip.staffmod.autotext;

import java.util.*;
public final class InMemoryAutoTextRepository implements AutoTextRepository {
 private final Map<String,AutoTextEntry> entries=new LinkedHashMap<String,AutoTextEntry>();
 public synchronized AutoTextEntry find(String id){return entries.get(id);}
 public synchronized List<AutoTextEntry> list(){return Collections.unmodifiableList(new ArrayList<AutoTextEntry>(entries.values()));}
 public synchronized void save(AutoTextEntry e){if(e==null)throw new IllegalArgumentException("entry");entries.put(e.getId(),e);}
 public synchronized boolean remove(String id){return entries.remove(id)!=null;}
}
package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.time.LocalDate;
import java.time.MonthDay;
import java.util.*;
public final class AnniversaryDateRegistry {
 private final Map<String,AnniversaryDateEntry> entries=new LinkedHashMap<String,AnniversaryDateEntry>();
 public synchronized void register(AnniversaryDateEntry e){if(e==null)throw new IllegalArgumentException("entry required");entries.put(e.getId(),e);}
 public synchronized boolean remove(String id){return id!=null&&entries.remove(id)!=null;}
 public synchronized AnniversaryDateEntry get(String id){return entries.get(id);}
 public synchronized List<AnniversaryDateEntry> snapshot(){return Collections.unmodifiableList(new ArrayList<AnniversaryDateEntry>(entries.values()));}
 public synchronized List<AnniversaryDateEntry> findMatches(LocalDate date){
  List<AnniversaryDateEntry> found=new ArrayList<AnniversaryDateEntry>();if(date!=null){MonthDay md=MonthDay.from(date);for(AnniversaryDateEntry e:entries.values())if(e.isEnabled()&&e.getDate().equals(md))found.add(e);}
  return Collections.unmodifiableList(found);
 }
 public synchronized int size(){return entries.size();} public synchronized void clear(){entries.clear();}
}

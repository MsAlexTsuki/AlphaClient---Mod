package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.LinkedHashMap; import java.util.List; import java.util.Map;
/** Synchronized insertion-ordered in-memory session repository. */
public final class InMemoryClickBurstRepository implements ClickBurstRepository {
 private final Map<String,ClickBurstSession> sessions=new LinkedHashMap<String,ClickBurstSession>();
 public synchronized boolean save(ClickBurstSession s){if(s==null||s.getId().length()==0||sessions.containsKey(s.getId()))return false;sessions.put(s.getId(),s);return true;}
 public synchronized ClickBurstSession find(String id){return sessions.get(id);}
 public synchronized List<ClickBurstSession> list(){return Collections.unmodifiableList(new ArrayList<ClickBurstSession>(sessions.values()));}
 public synchronized boolean remove(String id){return sessions.remove(id)!=null;} public synchronized void clear(){sessions.clear();}
}

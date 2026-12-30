package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
/** Synchronized insertion-ordered process-local session repository. */
public final class InMemoryClickConsistencyRepository implements ClickConsistencyRepository {
 private final Map<String,ClickConsistencySession> sessions=new LinkedHashMap<String,ClickConsistencySession>();
 public synchronized boolean save(ClickConsistencySession s){if(s==null||s.getId().length()==0||sessions.containsKey(s.getId()))return false;sessions.put(s.getId(),s);return true;}
 public synchronized ClickConsistencySession find(String id){return sessions.get(id);}
 public synchronized List<ClickConsistencySession> list(){return Collections.unmodifiableList(new ArrayList<ClickConsistencySession>(sessions.values()));}
 public synchronized boolean remove(String id){return sessions.remove(id)!=null;}public synchronized void clear(){sessions.clear();}
}

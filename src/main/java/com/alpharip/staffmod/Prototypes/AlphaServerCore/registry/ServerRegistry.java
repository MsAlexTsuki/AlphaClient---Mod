package com.alpharip.staffmod.Prototypes.AlphaServerCore.registry;
import com.alpharip.staffmod.Prototypes.AlphaServerCore.model.ServerRecord;import java.util.ArrayList;import java.util.Collection;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
public final class ServerRegistry {
 private final Map<String,ServerRecord> servers=new LinkedHashMap<String,ServerRecord>();
 public synchronized void put(ServerRecord s){if(s==null)throw new IllegalArgumentException("server");servers.put(s.getId(),s);}
 public synchronized ServerRecord get(String id){return servers.get(id);}public synchronized boolean remove(String id){return servers.remove(id)!=null;}
 public synchronized List<ServerRecord> getAll(){return Collections.unmodifiableList(new ArrayList<ServerRecord>(servers.values()));}
 public synchronized boolean contains(String id){return servers.containsKey(id);}public synchronized int size(){return servers.size();}
 public synchronized void replaceAll(Collection<ServerRecord> values){servers.clear();if(values!=null)for(ServerRecord s:values)if(s!=null)servers.put(s.getId(),s);}
}

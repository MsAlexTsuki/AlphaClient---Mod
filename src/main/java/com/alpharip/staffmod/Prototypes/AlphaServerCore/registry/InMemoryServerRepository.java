package com.alpharip.staffmod.Prototypes.AlphaServerCore.registry;
import com.alpharip.staffmod.Prototypes.AlphaServerCore.model.ServerRecord;import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class InMemoryServerRepository implements ServerRepository {
 private final List<ServerRecord> data=new ArrayList<ServerRecord>();
 public synchronized void save(List<ServerRecord> servers){data.clear();if(servers!=null)data.addAll(servers);}
 public synchronized List<ServerRecord> load(){return Collections.unmodifiableList(new ArrayList<ServerRecord>(data));}
}

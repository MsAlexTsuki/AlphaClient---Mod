package com.alpharip.staffmod.Prototypes.AlphaServerCore;
import com.alpharip.staffmod.Prototypes.AlphaServerCore.model.ServerCoreSnapshot;import com.alpharip.staffmod.Prototypes.AlphaServerCore.model.ServerRecord;import com.alpharip.staffmod.Prototypes.AlphaServerCore.registry.InMemoryServerRepository;import com.alpharip.staffmod.Prototypes.AlphaServerCore.registry.ServerRegistry;import com.alpharip.staffmod.Prototypes.AlphaServerCore.registry.ServerRepository;import com.alpharip.staffmod.Prototypes.AlphaServerCore.registry.ServerSelectionState;import com.alpharip.staffmod.Prototypes.AlphaServerCore.search.ServerQuery;import com.alpharip.staffmod.Prototypes.AlphaServerCore.search.ServerSearchService;import com.alpharip.staffmod.Prototypes.AlphaServerCore.search.ServerSortOrder;import com.alpharip.staffmod.Prototypes.AlphaServerCore.service.ServerDirectoryService;
import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Locale;import java.util.Map;
/** Standalone shared server-directory prototype. Legacy idea-stub methods remain available. */
public final class AlphaServerCore {
 public static final String FEATURE_NAME="Alpha Server Core";
 public static final String DESCRIPTION="Provides a central model for server records, tags and selected-server state.";
 private boolean enabled=true;private final Map<String,String> options=new LinkedHashMap<String,String>();private final List<String> records=new ArrayList<String>();
 private final ServerRegistry registry=new ServerRegistry();private final ServerSelectionState selection=new ServerSelectionState();private final ServerDirectoryService directory=new ServerDirectoryService(registry,selection);private final ServerRepository repository=new InMemoryServerRepository();
 public synchronized boolean isEnabled(){return enabled;}public synchronized void setEnabled(boolean value){enabled=value;}
 public synchronized void setOption(String key,String value){if(key==null||key.trim().isEmpty())return;if(value==null)options.remove(key);else options.put(key,value);}
 public synchronized String getOption(String key,String fallback){String value=options.get(key);return value==null?fallback:value;}
 public synchronized Map<String,String> getOptions(){return Collections.unmodifiableMap(new LinkedHashMap<String,String>(options));}
 public synchronized void record(String value){if(value!=null)records.add(value);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized List<String> searchRecords(String query){List<String> out=new ArrayList<String>();if(query==null||query.trim().isEmpty())return getRecords();String q=query.toLowerCase(Locale.ROOT);for(String v:records)if(v.toLowerCase(Locale.ROOT).contains(q))out.add(v);return Collections.unmodifiableList(out);}
 public synchronized void clearRecords(){records.clear();}
 public ServerDirectoryService getDirectory(){return directory;}public ServerRegistry getRegistry(){return registry;}public ServerSelectionState getSelection(){return selection;}
 public synchronized void save(){repository.save(registry.getAll());}public synchronized void load(){registry.replaceAll(repository.load());}
 public synchronized ServerCoreSnapshot snapshot(){return new ServerCoreSnapshot(registry.getAll(),selection.getSelectedServerId());}
 public List<ServerRecord> searchServers(ServerQuery query,ServerSortOrder sort){return new ServerSearchService().search(registry.getAll(),query,sort);}
}

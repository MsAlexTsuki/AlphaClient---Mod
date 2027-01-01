package com.alpharip.staffmod.Prototypes.AlphaServerCore.service;
import com.alpharip.staffmod.Prototypes.AlphaServerCore.model.ServerCoreEvent;import com.alpharip.staffmod.Prototypes.AlphaServerCore.model.ServerRecord;import com.alpharip.staffmod.Prototypes.AlphaServerCore.registry.ServerRegistry;import com.alpharip.staffmod.Prototypes.AlphaServerCore.registry.ServerSelectionState;import com.alpharip.staffmod.Prototypes.AlphaServerCore.search.ServerQuery;import com.alpharip.staffmod.Prototypes.AlphaServerCore.search.ServerSearchService;import com.alpharip.staffmod.Prototypes.AlphaServerCore.search.ServerSortOrder;import java.util.List;import java.util.UUID;
public final class ServerDirectoryService {
 private final ServerRegistry registry;private final ServerSelectionState selection;private final ServerSearchService search=new ServerSearchService();private final ServerRecordValidator validator=new ServerRecordValidator();private ServerCoreListener listener;
 public ServerDirectoryService(ServerRegistry registry,ServerSelectionState selection){this.registry=registry;this.selection=selection;}
 public synchronized void setListener(ServerCoreListener listener){this.listener=listener;}
 public synchronized ServerRecord create(String name,String address,String description){ServerRecord s=new ServerRecord(UUID.randomUUID().toString(),name,address,description,true,null);validator.validateNew(s,registry.getAll());registry.put(s);emit(ServerCoreEvent.Type.CREATED,s.getId());return s;}
 public synchronized boolean update(ServerRecord s){if(s==null||!registry.contains(s.getId()))return false;validator.validateNew(s,registry.getAll());registry.put(s);emit(ServerCoreEvent.Type.UPDATED,s.getId());return true;}
 public synchronized boolean remove(String id){if(!registry.remove(id))return false;if(id!=null&&id.equals(selection.getSelectedServerId()))selection.clear();emit(ServerCoreEvent.Type.REMOVED,id);return true;}
 public synchronized boolean select(String id){if(registry.get(id)==null)return false;selection.select(id);emit(ServerCoreEvent.Type.SELECTED,id);return true;}
 public synchronized List<ServerRecord> search(ServerQuery query,ServerSortOrder sort){return search.search(registry.getAll(),query,sort);}
 public synchronized void clear(){registry.replaceAll(null);selection.clear();emit(ServerCoreEvent.Type.CLEARED,null);}
 private void emit(ServerCoreEvent.Type type,String id){if(listener!=null)listener.onServerCoreEvent(new ServerCoreEvent(type,id,System.currentTimeMillis()));}
}

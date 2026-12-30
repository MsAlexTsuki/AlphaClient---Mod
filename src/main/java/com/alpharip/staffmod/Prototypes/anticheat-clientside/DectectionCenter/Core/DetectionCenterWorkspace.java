package com.alpharip.staffmod.detectioncenter.core;
import java.util.*;
/** Bounded cross-feature workspace indexing events published by every registered feature module. */
public final class DetectionCenterWorkspace implements DetectionCenterListener {
 private static final int MAX_INDEXED_EVENTS=5000;
 private final DetectionCenterBus bus; private final DetectionCenterRegistry registry;
 private final List<DetectionCenterEvent> indexed=new ArrayList<DetectionCenterEvent>();
 public DetectionCenterWorkspace(DetectionCenterBus bus,DetectionCenterRegistry registry){
  if(bus==null||registry==null)throw new IllegalArgumentException("bus and registry are required");
  this.bus=bus;this.registry=registry;indexed.addAll(bus.snapshot());trim();
  bus.subscribe(this);
 }
 public synchronized void onDetectionCenterEvent(DetectionCenterEvent event){if(event!=null){indexed.add(event);trim();}}
 private void trim(){while(indexed.size()>MAX_INDEXED_EVENTS)indexed.remove(0);}
 public synchronized List<DetectionCenterEvent> search(String moduleId,String eventType,String text){
  List<DetectionCenterEvent> result=new ArrayList<DetectionCenterEvent>();
  for(DetectionCenterEvent e:indexed){
   if(moduleId!=null&&!moduleId.equals(e.getModuleId()))continue;
   if(eventType!=null&&!eventType.equalsIgnoreCase(e.getType()))continue;
   if(text!=null&&!text.trim().isEmpty()&&!e.getPayload().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT)))continue;
   result.add(e);
  }
  return Collections.unmodifiableList(result);
 }
 public synchronized DetectionCenterWorkspaceSnapshot snapshot(){return new DetectionCenterWorkspaceSnapshot(indexed);}
 public synchronized List<DetectionCenterEvent> recent(int limit){
  int safe=Math.max(0,Math.min(limit,indexed.size()));return Collections.unmodifiableList(new ArrayList<DetectionCenterEvent>(indexed.subList(indexed.size()-safe,indexed.size())));
 }
 public DetectionCenterModule getModule(String id){return registry.get(id);}
 public synchronized int getIndexedEventCount(){return indexed.size();}
 public synchronized void clearIndex(){indexed.clear();}
 public void close(){bus.unsubscribe(this);}
}
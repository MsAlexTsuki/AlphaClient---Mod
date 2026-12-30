package com.alpharip.staffmod.detectioncenter.permissionguard;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionPermissionGuard records. */
public final class PermissionGuardRepository {
 private final int capacity; private final LinkedHashMap<String,PermissionGuardRecord> records=new LinkedHashMap<String,PermissionGuardRecord>();
 public PermissionGuardRepository(){this(2000);}
 public PermissionGuardRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(PermissionGuardRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized PermissionGuardRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<PermissionGuardRecord> query(PermissionGuardQuery query){
  PermissionGuardQuery actual=query==null?PermissionGuardQuery.all():query;List<PermissionGuardRecord> result=new ArrayList<PermissionGuardRecord>();
  for(PermissionGuardRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<PermissionGuardRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<PermissionGuardRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}
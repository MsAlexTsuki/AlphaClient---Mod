package com.alpharip.staffmod.detectioncenter.profiles;
import java.util.*;
/** Bounded, insertion-ordered repository for DetectionProfiles records. */
public final class ProfilesRepository {
 private final int capacity; private final LinkedHashMap<String,ProfilesRecord> records=new LinkedHashMap<String,ProfilesRecord>();
 public ProfilesRepository(){this(2000);}
 public ProfilesRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized boolean save(ProfilesRecord record){
  if(record==null||records.containsKey(record.getId()))return false;
  records.put(record.getId(),record);
  while(records.size()>capacity){String first=records.keySet().iterator().next();records.remove(first);}
  return true;
 }
 public synchronized ProfilesRecord get(String id){return id==null?null:records.get(id);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
 public synchronized List<ProfilesRecord> query(ProfilesQuery query){
  ProfilesQuery actual=query==null?ProfilesQuery.all():query;List<ProfilesRecord> result=new ArrayList<ProfilesRecord>();
  for(ProfilesRecord record:records.values())if(actual.matches(record))result.add(record);
  return Collections.unmodifiableList(result);
 }
 public synchronized List<ProfilesRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<ProfilesRecord>(records.values()));}
 public synchronized int size(){return records.size();}
 public synchronized void clear(){records.clear();}
 public int getCapacity(){return capacity;}
}
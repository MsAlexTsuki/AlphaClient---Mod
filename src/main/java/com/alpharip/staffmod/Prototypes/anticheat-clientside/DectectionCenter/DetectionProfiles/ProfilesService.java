package com.alpharip.staffmod.detectioncenter.profiles;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionProfiles. */
public final class ProfilesService {
 private final ProfilesRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ProfilesService(){this(2000);} public ProfilesService(int capacity){repository=new ProfilesRepository(capacity);}
 public ProfilesRecord record(String kind,String payload,long timestampMillis){
  ProfilesRecord value=new ProfilesRecord("Profiles-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionProfiles record");
  return value;
 }
 public ProfilesRecord recordProfileChange(long timestampMillis, String profile, String setting, String value){return record(profile, setting + "=" + value, timestampMillis);}
 public List<ProfilesRecord> search(ProfilesQuery query){return repository.query(query);}
 public List<ProfilesRecord> snapshot(){return repository.snapshot();}
 public ProfilesAnalytics.Report analyze(){return new ProfilesAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ProfilesRepository getRepository(){return repository;}
}
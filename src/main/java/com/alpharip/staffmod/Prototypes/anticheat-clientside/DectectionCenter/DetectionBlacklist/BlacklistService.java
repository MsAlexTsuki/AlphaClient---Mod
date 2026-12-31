package com.alpharip.staffmod.detectioncenter.blacklist;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionBlacklist. */
public final class BlacklistService {
 private final BlacklistRepository repository; private final AtomicLong sequence=new AtomicLong();
 public BlacklistService(){this(2000);} public BlacklistService(int capacity){repository=new BlacklistRepository(capacity);}
 public BlacklistRecord record(String kind,String payload,long timestampMillis){
  BlacklistRecord value=new BlacklistRecord("Blacklist-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionBlacklist record");
  return value;
 }
 public BlacklistRecord recordBlacklistChange(long timestampMillis, String identifier, String action){return record(action, identifier, timestampMillis);}
 public List<BlacklistRecord> search(BlacklistQuery query){return repository.query(query);}
 public List<BlacklistRecord> snapshot(){return repository.snapshot();}
 public BlacklistAnalytics.Report analyze(){return new BlacklistAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public BlacklistRepository getRepository(){return repository;}
}
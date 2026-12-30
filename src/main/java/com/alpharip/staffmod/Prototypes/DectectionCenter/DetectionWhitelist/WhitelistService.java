package com.alpharip.staffmod.detectioncenter.whitelist;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionWhitelist. */
public final class WhitelistService {
 private final WhitelistRepository repository; private final AtomicLong sequence=new AtomicLong();
 public WhitelistService(){this(2000);} public WhitelistService(int capacity){repository=new WhitelistRepository(capacity);}
 public WhitelistRecord record(String kind,String payload,long timestampMillis){
  WhitelistRecord value=new WhitelistRecord("Whitelist-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionWhitelist record");
  return value;
 }
 public WhitelistRecord recordWhitelistChange(long timestampMillis, String identifier, String action){return record(action, identifier, timestampMillis);}
 public List<WhitelistRecord> search(WhitelistQuery query){return repository.query(query);}
 public List<WhitelistRecord> snapshot(){return repository.snapshot();}
 public WhitelistAnalytics.Report analyze(){return new WhitelistAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public WhitelistRepository getRepository(){return repository;}
}
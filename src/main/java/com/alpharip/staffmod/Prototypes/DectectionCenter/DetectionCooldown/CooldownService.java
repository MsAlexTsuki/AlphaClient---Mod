package com.alpharip.staffmod.detectioncenter.cooldown;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionCooldown. */
public final class CooldownService {
 private final CooldownRepository repository; private final AtomicLong sequence=new AtomicLong();
 public CooldownService(){this(2000);} public CooldownService(int capacity){repository=new CooldownRepository(capacity);}
 public CooldownRecord record(String kind,String payload,long timestampMillis){
  CooldownRecord value=new CooldownRecord("Cooldown-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionCooldown record");
  return value;
 }
 public CooldownRecord recordCooldownDecision(long timestampMillis, String key, boolean allowed){return record(allowed ? "ALLOWED" : "BLOCKED", key, timestampMillis);}
 public List<CooldownRecord> search(CooldownQuery query){return repository.query(query);}
 public List<CooldownRecord> snapshot(){return repository.snapshot();}
 public CooldownAnalytics.Report analyze(){return new CooldownAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public CooldownRepository getRepository(){return repository;}
}
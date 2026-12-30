package com.alpharip.staffmod.detectioncenter.privacyfilter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionPrivacyFilter. */
public final class PrivacyFilterService {
 private final PrivacyFilterRepository repository; private final AtomicLong sequence=new AtomicLong();
 public PrivacyFilterService(){this(2000);} public PrivacyFilterService(int capacity){repository=new PrivacyFilterRepository(capacity);}
 public PrivacyFilterRecord record(String kind,String payload,long timestampMillis){
  PrivacyFilterRecord value=new PrivacyFilterRecord("PrivacyFilter-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionPrivacyFilter record");
  return value;
 }
 public PrivacyFilterRecord recordRedaction(long timestampMillis, String field, String result){return record(field, result, timestampMillis);}
 public List<PrivacyFilterRecord> search(PrivacyFilterQuery query){return repository.query(query);}
 public List<PrivacyFilterRecord> snapshot(){return repository.snapshot();}
 public PrivacyFilterAnalytics.Report analyze(){return new PrivacyFilterAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public PrivacyFilterRepository getRepository(){return repository;}
}
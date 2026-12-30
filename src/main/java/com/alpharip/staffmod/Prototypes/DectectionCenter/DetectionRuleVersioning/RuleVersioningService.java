package com.alpharip.staffmod.detectioncenter.ruleversioning;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionRuleVersioning. */
public final class RuleVersioningService {
 private final RuleVersioningRepository repository; private final AtomicLong sequence=new AtomicLong();
 public RuleVersioningService(){this(2000);} public RuleVersioningService(int capacity){repository=new RuleVersioningRepository(capacity);}
 public RuleVersioningRecord record(String kind,String payload,long timestampMillis){
  RuleVersioningRecord value=new RuleVersioningRecord("RuleVersioning-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionRuleVersioning record");
  return value;
 }
 public RuleVersioningRecord recordVersion(long timestampMillis, String ruleId, String version, String checksum){return record(ruleId, version + "|" + checksum, timestampMillis);}
 public List<RuleVersioningRecord> search(RuleVersioningQuery query){return repository.query(query);}
 public List<RuleVersioningRecord> snapshot(){return repository.snapshot();}
 public RuleVersioningAnalytics.Report analyze(){return new RuleVersioningAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public RuleVersioningRepository getRepository(){return repository;}
}
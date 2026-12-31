package com.alpharip.staffmod.detectioncenter.rulerollback;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionRuleRollback. */
public final class RuleRollbackService {
 private final RuleRollbackRepository repository; private final AtomicLong sequence=new AtomicLong();
 public RuleRollbackService(){this(2000);} public RuleRollbackService(int capacity){repository=new RuleRollbackRepository(capacity);}
 public RuleRollbackRecord record(String kind,String payload,long timestampMillis){
  RuleRollbackRecord value=new RuleRollbackRecord("RuleRollback-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionRuleRollback record");
  return value;
 }
 public RuleRollbackRecord recordRollback(long timestampMillis, String ruleId, String version){return record(ruleId, version, timestampMillis);}
 public List<RuleRollbackRecord> search(RuleRollbackQuery query){return repository.query(query);}
 public List<RuleRollbackRecord> snapshot(){return repository.snapshot();}
 public RuleRollbackAnalytics.Report analyze(){return new RuleRollbackAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public RuleRollbackRepository getRepository(){return repository;}
}
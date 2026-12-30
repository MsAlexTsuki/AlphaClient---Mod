package com.alpharip.staffmod.detectioncenter.ruleimporter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionRuleImporter. */
public final class RuleImporterService {
 private final RuleImporterRepository repository; private final AtomicLong sequence=new AtomicLong();
 public RuleImporterService(){this(2000);} public RuleImporterService(int capacity){repository=new RuleImporterRepository(capacity);}
 public RuleImporterRecord record(String kind,String payload,long timestampMillis){
  RuleImporterRecord value=new RuleImporterRecord("RuleImporter-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionRuleImporter record");
  return value;
 }
 public RuleImporterRecord recordRuleImport(long timestampMillis, String ruleId, String status){return record(ruleId, status, timestampMillis);}
 public List<RuleImporterRecord> search(RuleImporterQuery query){return repository.query(query);}
 public List<RuleImporterRecord> snapshot(){return repository.snapshot();}
 public RuleImporterAnalytics.Report analyze(){return new RuleImporterAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public RuleImporterRepository getRepository(){return repository;}
}
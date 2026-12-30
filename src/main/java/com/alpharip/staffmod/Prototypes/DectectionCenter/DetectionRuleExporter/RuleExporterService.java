package com.alpharip.staffmod.detectioncenter.ruleexporter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionRuleExporter. */
public final class RuleExporterService {
 private final RuleExporterRepository repository; private final AtomicLong sequence=new AtomicLong();
 public RuleExporterService(){this(2000);} public RuleExporterService(int capacity){repository=new RuleExporterRepository(capacity);}
 public RuleExporterRecord record(String kind,String payload,long timestampMillis){
  RuleExporterRecord value=new RuleExporterRecord("RuleExporter-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionRuleExporter record");
  return value;
 }
 public RuleExporterRecord recordRuleExport(long timestampMillis, String ruleId, String format){return record(ruleId, format, timestampMillis);}
 public List<RuleExporterRecord> search(RuleExporterQuery query){return repository.query(query);}
 public List<RuleExporterRecord> snapshot(){return repository.snapshot();}
 public RuleExporterAnalytics.Report analyze(){return new RuleExporterAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public RuleExporterRepository getRepository(){return repository;}
}
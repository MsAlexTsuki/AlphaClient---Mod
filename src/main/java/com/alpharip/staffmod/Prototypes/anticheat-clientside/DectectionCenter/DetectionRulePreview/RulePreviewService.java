package com.alpharip.staffmod.detectioncenter.rulepreview;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionRulePreview. */
public final class RulePreviewService {
 private final RulePreviewRepository repository; private final AtomicLong sequence=new AtomicLong();
 public RulePreviewService(){this(2000);} public RulePreviewService(int capacity){repository=new RulePreviewRepository(capacity);}
 public RulePreviewRecord record(String kind,String payload,long timestampMillis){
  RulePreviewRecord value=new RulePreviewRecord("RulePreview-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionRulePreview record");
  return value;
 }
 public RulePreviewRecord recordRulePreview(long timestampMillis, String ruleId, String previewResult){return record(ruleId, previewResult, timestampMillis);}
 public List<RulePreviewRecord> search(RulePreviewQuery query){return repository.query(query);}
 public List<RulePreviewRecord> snapshot(){return repository.snapshot();}
 public RulePreviewAnalytics.Report analyze(){return new RulePreviewAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public RulePreviewRepository getRepository(){return repository;}
}
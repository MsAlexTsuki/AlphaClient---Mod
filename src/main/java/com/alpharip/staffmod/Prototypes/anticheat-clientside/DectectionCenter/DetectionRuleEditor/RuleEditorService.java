package com.alpharip.staffmod.detectioncenter.ruleeditor;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionRuleEditor. */
public final class RuleEditorService {
 private final RuleEditorRepository repository; private final AtomicLong sequence=new AtomicLong();
 public RuleEditorService(){this(2000);} public RuleEditorService(int capacity){repository=new RuleEditorRepository(capacity);}
 public RuleEditorRecord record(String kind,String payload,long timestampMillis){
  RuleEditorRecord value=new RuleEditorRecord("RuleEditor-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionRuleEditor record");
  return value;
 }
 public RuleEditorRecord recordRuleDraft(long timestampMillis, String ruleId, String expression){return record(ruleId, expression, timestampMillis);}
 public List<RuleEditorRecord> search(RuleEditorQuery query){return repository.query(query);}
 public List<RuleEditorRecord> snapshot(){return repository.snapshot();}
 public RuleEditorAnalytics.Report analyze(){return new RuleEditorAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public RuleEditorRepository getRepository(){return repository;}
}
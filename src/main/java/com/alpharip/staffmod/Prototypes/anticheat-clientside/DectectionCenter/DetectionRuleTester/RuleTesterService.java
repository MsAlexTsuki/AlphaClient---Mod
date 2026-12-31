package com.alpharip.staffmod.detectioncenter.ruletester;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionRuleTester. */
public final class RuleTesterService {
 private final RuleTesterRepository repository; private final AtomicLong sequence=new AtomicLong();
 public RuleTesterService(){this(2000);} public RuleTesterService(int capacity){repository=new RuleTesterRepository(capacity);}
 public RuleTesterRecord record(String kind,String payload,long timestampMillis){
  RuleTesterRecord value=new RuleTesterRecord("RuleTester-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionRuleTester record");
  return value;
 }
 public RuleTesterRecord recordTestResult(long timestampMillis, String ruleId, boolean passed, String details){return record(passed ? "PASS" : "FAIL", ruleId + "|" + details, timestampMillis);}
 public List<RuleTesterRecord> search(RuleTesterQuery query){return repository.query(query);}
 public List<RuleTesterRecord> snapshot(){return repository.snapshot();}
 public RuleTesterAnalytics.Report analyze(){return new RuleTesterAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public RuleTesterRepository getRepository(){return repository;}
}
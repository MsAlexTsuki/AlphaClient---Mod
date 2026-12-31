package com.alpharip.staffmod.detectioncenter.ruleprofiles;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionRuleProfiles. */
public final class RuleProfilesService {
 private final RuleProfilesRepository repository; private final AtomicLong sequence=new AtomicLong();
 public RuleProfilesService(){this(2000);} public RuleProfilesService(int capacity){repository=new RuleProfilesRepository(capacity);}
 public RuleProfilesRecord record(String kind,String payload,long timestampMillis){
  RuleProfilesRecord value=new RuleProfilesRecord("RuleProfiles-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionRuleProfiles record");
  return value;
 }
 public RuleProfilesRecord recordProfileRule(long timestampMillis, String profile, String ruleId){return record(profile, ruleId, timestampMillis);}
 public List<RuleProfilesRecord> search(RuleProfilesQuery query){return repository.query(query);}
 public List<RuleProfilesRecord> snapshot(){return repository.snapshot();}
 public RuleProfilesAnalytics.Report analyze(){return new RuleProfilesAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public RuleProfilesRepository getRepository(){return repository;}
}
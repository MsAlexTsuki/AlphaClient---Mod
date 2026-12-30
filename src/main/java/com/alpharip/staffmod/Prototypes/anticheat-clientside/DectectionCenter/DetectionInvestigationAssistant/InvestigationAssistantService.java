package com.alpharip.staffmod.detectioncenter.investigationassistant;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionInvestigationAssistant. */
public final class InvestigationAssistantService {
 private final InvestigationAssistantRepository repository; private final AtomicLong sequence=new AtomicLong();
 public InvestigationAssistantService(){this(2000);} public InvestigationAssistantService(int capacity){repository=new InvestigationAssistantRepository(capacity);}
 public InvestigationAssistantRecord record(String kind,String payload,long timestampMillis){
  InvestigationAssistantRecord value=new InvestigationAssistantRecord("InvestigationAssistant-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionInvestigationAssistant record");
  return value;
 }
 public InvestigationAssistantRecord recordInvestigationStep(long timestampMillis, String caseId, String step, String status){return record(caseId, step + "|" + status, timestampMillis);}
 public List<InvestigationAssistantRecord> search(InvestigationAssistantQuery query){return repository.query(query);}
 public List<InvestigationAssistantRecord> snapshot(){return repository.snapshot();}
 public InvestigationAssistantAnalytics.Report analyze(){return new InvestigationAssistantAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public InvestigationAssistantRepository getRepository(){return repository;}
}
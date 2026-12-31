package com.alpharip.staffmod.detectioncenter.evidenceautolinker;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionEvidenceAutoLinker. */
public final class EvidenceAutoLinkerService {
 private final EvidenceAutoLinkerRepository repository; private final AtomicLong sequence=new AtomicLong();
 public EvidenceAutoLinkerService(){this(2000);} public EvidenceAutoLinkerService(int capacity){repository=new EvidenceAutoLinkerRepository(capacity);}
 public EvidenceAutoLinkerRecord record(String kind,String payload,long timestampMillis){
  EvidenceAutoLinkerRecord value=new EvidenceAutoLinkerRecord("EvidenceAutoLinker-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionEvidenceAutoLinker record");
  return value;
 }
 public EvidenceAutoLinkerRecord linkEvidence(long timestampMillis, String caseId, String evidenceReference){return record(caseId, evidenceReference, timestampMillis);}
 public List<EvidenceAutoLinkerRecord> search(EvidenceAutoLinkerQuery query){return repository.query(query);}
 public List<EvidenceAutoLinkerRecord> snapshot(){return repository.snapshot();}
 public EvidenceAutoLinkerAnalytics.Report analyze(){return new EvidenceAutoLinkerAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public EvidenceAutoLinkerRepository getRepository(){return repository;}
}
package com.alpharip.staffmod.detectioncenter.reviewmode;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionReviewMode. */
public final class ReviewModeService {
 private final ReviewModeRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ReviewModeService(){this(2000);} public ReviewModeService(int capacity){repository=new ReviewModeRepository(capacity);}
 public ReviewModeRecord record(String kind,String payload,long timestampMillis){
  ReviewModeRecord value=new ReviewModeRecord("ReviewMode-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionReviewMode record");
  return value;
 }
 public ReviewModeRecord recordReviewDecision(long timestampMillis, String caseId, String decision, String reviewer){return record(caseId, decision + "|" + reviewer, timestampMillis);}
 public List<ReviewModeRecord> search(ReviewModeQuery query){return repository.query(query);}
 public List<ReviewModeRecord> snapshot(){return repository.snapshot();}
 public ReviewModeAnalytics.Report analyze(){return new ReviewModeAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ReviewModeRepository getRepository(){return repository;}
}
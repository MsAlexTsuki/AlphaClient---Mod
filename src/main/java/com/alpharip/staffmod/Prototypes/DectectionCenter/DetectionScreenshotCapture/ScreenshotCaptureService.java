package com.alpharip.staffmod.detectioncenter.screenshotcapture;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionScreenshotCapture. */
public final class ScreenshotCaptureService {
 private final ScreenshotCaptureRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ScreenshotCaptureService(){this(2000);} public ScreenshotCaptureService(int capacity){repository=new ScreenshotCaptureRepository(capacity);}
 public ScreenshotCaptureRecord record(String kind,String payload,long timestampMillis){
  ScreenshotCaptureRecord value=new ScreenshotCaptureRecord("ScreenshotCapture-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionScreenshotCapture record");
  return value;
 }
 public ScreenshotCaptureRecord recordScreenshotReference(long timestampMillis, String caseId, String reference){return record(caseId, reference, timestampMillis);}
 public List<ScreenshotCaptureRecord> search(ScreenshotCaptureQuery query){return repository.query(query);}
 public List<ScreenshotCaptureRecord> snapshot(){return repository.snapshot();}
 public ScreenshotCaptureAnalytics.Report analyze(){return new ScreenshotCaptureAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ScreenshotCaptureRepository getRepository(){return repository;}
}
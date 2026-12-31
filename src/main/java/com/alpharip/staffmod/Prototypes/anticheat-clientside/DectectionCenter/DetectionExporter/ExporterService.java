package com.alpharip.staffmod.detectioncenter.exporter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionExporter. */
public final class ExporterService {
 private final ExporterRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ExporterService(){this(2000);} public ExporterService(int capacity){repository=new ExporterRepository(capacity);}
 public ExporterRecord record(String kind,String payload,long timestampMillis){
  ExporterRecord value=new ExporterRecord("Exporter-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionExporter record");
  return value;
 }
 public ExporterRecord recordExport(long timestampMillis, String format, int itemCount){return record(format, Integer.toString(itemCount), timestampMillis);}
 public List<ExporterRecord> search(ExporterQuery query){return repository.query(query);}
 public List<ExporterRecord> snapshot(){return repository.snapshot();}
 public ExporterAnalytics.Report analyze(){return new ExporterAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ExporterRepository getRepository(){return repository;}
}
package com.alpharip.staffmod.detectioncenter.importer;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionImporter. */
public final class ImporterService {
 private final ImporterRepository repository; private final AtomicLong sequence=new AtomicLong();
 public ImporterService(){this(2000);} public ImporterService(int capacity){repository=new ImporterRepository(capacity);}
 public ImporterRecord record(String kind,String payload,long timestampMillis){
  ImporterRecord value=new ImporterRecord("Importer-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionImporter record");
  return value;
 }
 public ImporterRecord recordImport(long timestampMillis, String source, int itemCount){return record(source, Integer.toString(itemCount), timestampMillis);}
 public List<ImporterRecord> search(ImporterQuery query){return repository.query(query);}
 public List<ImporterRecord> snapshot(){return repository.snapshot();}
 public ImporterAnalytics.Report analyze(){return new ImporterAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public ImporterRepository getRepository(){return repository;}
}
package com.alpharip.staffmod.detectioncenter.debugconsole;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionDebugConsole. */
public final class DebugConsoleService {
 private final DebugConsoleRepository repository; private final AtomicLong sequence=new AtomicLong();
 public DebugConsoleService(){this(2000);} public DebugConsoleService(int capacity){repository=new DebugConsoleRepository(capacity);}
 public DebugConsoleRecord record(String kind,String payload,long timestampMillis){
  DebugConsoleRecord value=new DebugConsoleRecord("DebugConsole-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionDebugConsole record");
  return value;
 }
 public DebugConsoleRecord writeMessage(long timestampMillis, String level, String message){return record(level, message, timestampMillis);}
 public List<DebugConsoleRecord> search(DebugConsoleQuery query){return repository.query(query);}
 public List<DebugConsoleRecord> snapshot(){return repository.snapshot();}
 public DebugConsoleAnalytics.Report analyze(){return new DebugConsoleAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public DebugConsoleRepository getRepository(){return repository;}
}
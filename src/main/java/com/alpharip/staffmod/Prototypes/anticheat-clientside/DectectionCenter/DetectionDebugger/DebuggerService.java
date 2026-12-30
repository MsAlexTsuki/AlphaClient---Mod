package com.alpharip.staffmod.detectioncenter.debugger;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionDebugger. */
public final class DebuggerService {
 private final DebuggerRepository repository; private final AtomicLong sequence=new AtomicLong();
 public DebuggerService(){this(2000);} public DebuggerService(int capacity){repository=new DebuggerRepository(capacity);}
 public DebuggerRecord record(String kind,String payload,long timestampMillis){
  DebuggerRecord value=new DebuggerRecord("Debugger-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionDebugger record");
  return value;
 }
 public DebuggerRecord recordDebugStep(long timestampMillis, String sessionId, String detail){return record(sessionId, detail, timestampMillis);}
 public List<DebuggerRecord> search(DebuggerQuery query){return repository.query(query);}
 public List<DebuggerRecord> snapshot(){return repository.snapshot();}
 public DebuggerAnalytics.Report analyze(){return new DebuggerAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public DebuggerRepository getRepository(){return repository;}
}
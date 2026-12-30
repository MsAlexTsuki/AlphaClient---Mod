package com.alpharip.staffmod.detectioncenter.graph;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionGraph. */
public final class GraphService {
 private final GraphRepository repository; private final AtomicLong sequence=new AtomicLong();
 public GraphService(){this(2000);} public GraphService(int capacity){repository=new GraphRepository(capacity);}
 public GraphRecord record(String kind,String payload,long timestampMillis){
  GraphRecord value=new GraphRecord("Graph-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionGraph record");
  return value;
 }
 public GraphRecord connectNodes(long timestampMillis, String from, String to){return record(from, to, timestampMillis);}
 public List<GraphRecord> search(GraphQuery query){return repository.query(query);}
 public List<GraphRecord> snapshot(){return repository.snapshot();}
 public GraphAnalytics.Report analyze(){return new GraphAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public GraphRepository getRepository(){return repository;}
}